package dao;
import java.sql.*;
import conexionSqlServer.conexion;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;
import modelo.Usuario;
import modelo.seccion;
import org.mindrot.jbcrypt.BCrypt;
public class UsuariDAO
{
   private static final String usp_login=
                   "EXEC RRHH.usp_login @usuario = ?";
   
   public Usuario validarusuario(String Usuario, String contrasenaIngresada)
           throws SQLException
   {
    try (Connection cn = conexion.getConnection();
         CallableStatement cs = cn.prepareCall(usp_login)) 
    {
        cs.setString(1,Usuario);
        
        try(ResultSet rs =cs.executeQuery())
        {
            if(rs.next())
            {
               String Hashbd = rs.getString("contrasena");
               if(BCrypt.checkpw(contrasenaIngresada,Hashbd))
               {
                    Empleado emp = new Empleado();
                    emp.setCodPersona(rs.getInt("cod_empleado"));
                    emp.setNombre(rs.getString("nombre_completo"));
                    emp.setCargo(rs.getString("cargo"));
                    emp.setNumserie(rs.getString("num_serie"));

                    Usuario us = new Usuario();
                    us.setCodUsuario(rs.getInt("cod_usuario"));
                    us.setNomUsuario(rs.getString("nom_usuario"));
                    us.setEmpleado(emp);
                    return us;
               }
            }
        }
    return null;
   }
  }
    public boolean agregarUsuario(Usuario us, String contrasenaPlano) throws SQLException {
        String sql = "INSERT INTO RRHH.USUARIO (nom_usuario, contrasena, estado, cod_empleado) "
                + "VALUES (?, ?, 1, ?)";

        String hash = BCrypt.hashpw(contrasenaPlano, BCrypt.gensalt());

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, us.getNomUsuario());
            ps.setString(2, hash);
            ps.setInt(3, us.getEmpleado().getCodPersona());
            return ps.executeUpdate() > 0;
        }
    }

    public String existeUsuario(String nomUsuario, int codEmpleado) throws SQLException {
        String sql = "SELECT nom_usuario, cod_empleado FROM RRHH.USUARIO "
                + "WHERE nom_usuario = ? OR cod_empleado = ?";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nomUsuario);
            ps.setInt(2, codEmpleado);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    if (nomUsuario.equalsIgnoreCase(rs.getString("nom_usuario"))) {
                        return "usuario";
                    }
                    return "empleado";
                }
            }
        }
        return "ninguno";
    }
    public Usuario buscarPorNombre(String nomUsuario) {
        String sql = "SELECT * FROM RRHH.VW_USUARIO WHERE nom_usuario = ?";
        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nomUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Empleado emp = new Empleado();
                    emp.setCodPersona(rs.getInt("cod_empleado"));
                    emp.setNombre(rs.getString("nombre"));
                    emp.setApellido(rs.getString("apellido"));
                    emp.setCargo(rs.getString("cargo"));

                    Usuario us = new Usuario();
                    us.setCodUsuario(rs.getInt("cod_usuario"));
                    us.setNomUsuario(rs.getString("nom_usuario"));
                    us.setEmpleado(emp);
                    return us;
                }
            }
        } catch (SQLException x) {
            JOptionPane.showMessageDialog(null, "Error al buscar el usuario: " + x.getMessage());
        }
        return null;
    }
    public DefaultTableModel buscarUsuario(String texto) {
        String[] titulos = {"Usuario", "Empleado", "Cargo", "Estado"};
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        boolean admin = "ADMINISTRADOR".equals(
                seccion.getUsuario().getEmpleado().getCargo());
        boolean hayTexto = texto != null && !texto.isBlank();

        String sql = "SELECT * FROM RRHH.VW_USUARIO";
        if (!admin) {
            sql += " WHERE estado = 1";               // los demás solo ven activos
        }
        if (hayTexto) {
            sql += (admin ? " WHERE" : " AND")
                    + " (nom_usuario LIKE ? OR nombre LIKE ?"
                    + " OR apellido LIKE ? OR cargo LIKE ?)";
        }
        sql += " ORDER BY cod_usuario";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            if (hayTexto) {
                String buscar = "%" + texto.trim() + "%";
                for (int i = 1; i <= 4; i++) {
                    ps.setString(i, buscar);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Object[] fila = {
                        rs.getString("nom_usuario"),
                        rs.getString("nombre") + " " + rs.getString("apellido"),
                        rs.getString("cargo"),
                        rs.getBoolean("estado") ? "ACTIVO" : "INACTIVO"
                    };
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los usuarios.\n" + e.getMessage(),
                    "Error al buscar usuarios", JOptionPane.ERROR_MESSAGE);
        }
        return modelo;
    }
    public void modificarUsuario(int codUsuario, String nomUsuario, String nuevaContrasena)
            throws SQLException {
        boolean cambiaClave = nuevaContrasena != null && !nuevaContrasena.isEmpty();
        String sql = "UPDATE RRHH.USUARIO SET nom_usuario = ?"
                + (cambiaClave ? ", contrasena = ?" : "")
                + " WHERE cod_usuario = ?";
        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            int i = 1;
            ps.setString(i++, nomUsuario);
            if (cambiaClave) {
                ps.setString(i++, BCrypt.hashpw(nuevaContrasena, BCrypt.gensalt()));
            }
            ps.setInt(i, codUsuario);
            ps.executeUpdate();
        }
    }

    public void cambiarEstado(int codUsuario, boolean activo) throws SQLException {
        String sql = "UPDATE RRHH.USUARIO SET estado = ? WHERE cod_usuario = ?";
        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setBoolean(1, activo);
            ps.setInt(2, codUsuario);
            ps.executeUpdate();
        }
    }
    public boolean existeNombre(String nomUsuario, int codUsuario) throws SQLException {
        String sql = "SELECT 1 FROM RRHH.USUARIO WHERE nom_usuario = ? AND cod_usuario <> ?";
        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, nomUsuario);
            ps.setInt(2, codUsuario);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }
}
