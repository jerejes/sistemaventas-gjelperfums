package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Proveedor;
import conexionSqlServer.conexion;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class ProveedorDAO {
    private String siguienteSerie(Connection cn) throws SQLException {
        try (Statement st = cn.createStatement(); 
               ResultSet rs = st.executeQuery("SELECT COUNT(*) + 1 FROM compras.PROVEEDOR")) {
               rs.next();
            return String.format("PROV%05d", rs.getInt(1));
        }
    }
    public void insertarproveedor( Proveedor prov) throws SQLException
    {
        String sql = "INSERT INTO compras.PROVEEDOR "
                + "(num_serie, nom_empresa, ruc, telefono, calle, avenida, distrito, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = conexion.getConnection())
        {
            prov.setNumserie(siguienteSerie(cn));
        try (PreparedStatement ps = cn.prepareStatement(sql)) 
        {
                ps.setString(1, prov.getNumserie());
                ps.setString(2, prov.getNomEmpresa());
                ps.setString(3, prov.getRuc());
                ps.setString(4, prov.getTelefono());
                ps.setString(5, prov.getCalle());
                ps.setString(6, prov.getAvenida());
                ps.setString(7, prov.getDistrito());
                ps.setString(8, prov.getEstado());
                ps.executeUpdate();
         }
        }
    }
    public String existeprov(Proveedor prov, int codigo)
    {
        String sql = "SELECT ruc, nom_empresa, telefono FROM COMPRAS.PROVEEDOR "
                + "WHERE (ruc = ? OR nom_empresa = ? OR telefono = ?)";

        if (codigo != 0)
        {
            sql += " AND cod_proveedor <> ?";
        }

        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, prov.getRuc());
            ps.setString(2, prov.getNomEmpresa());
            ps.setString(3, prov.getTelefono());
            if (codigo != 0)
            {
                ps.setInt(4, codigo);
            }

            try (ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    String rucbd = rs.getString("ruc");
                    String telefbd = rs.getString("telefono");
                    String nombd = rs.getString("nom_empresa");

                    if (rucbd.equalsIgnoreCase(prov.getRuc()))
                    {
                        return "ruc";
                    }
                    else if (telefbd.equalsIgnoreCase(prov.getTelefono()))
                    {
                        return "telef";
                    }
                    else if (nombd.equalsIgnoreCase(prov.getNomEmpresa()))
                    {
                        return "nombre";
                    }
                }
            }
        }
        catch (SQLException x)
        {
            JOptionPane.showMessageDialog(null, "Error al buscar un proveedor existente" + x);
        }
        return "vacio";
    }
    public DefaultTableModel buscarProveedor(String texto, String cargo) {

        String[] titulos = {
            "N° Serie", "Nombre de empresa", "RUC",
            "Teléfono", "Ubicación", "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        boolean admin = "ADMINISTRADOR".equalsIgnoreCase(cargo);

        String sql = "SELECT * FROM COMPRAS.PROVEEDOR";

        if (!admin) {
            sql += " WHERE estado = 'ACTIVO'";
        }

        boolean hayTexto = texto != null && !texto.isBlank();

        if (hayTexto) {
            sql += admin ? " WHERE " : " AND ";
            sql += "(num_serie LIKE ? OR nom_empresa LIKE ? OR ruc LIKE ?)";
        }

        sql += " ORDER BY num_serie";

        try (Connection cn = conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {

            if (hayTexto) {
                String buscar = "%" + texto.trim() + "%";

                for (int i = 1; i <= 3; i++) {
                    ps.setString(i, buscar);
                }
            }

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {

                    Proveedor prov = new Proveedor(
                            rs.getInt("cod_proveedor"),
                            rs.getString("num_serie"),
                            rs.getString("nom_empresa"),
                            rs.getString("ruc"),
                            rs.getString("telefono"),
                            rs.getString("calle"),
                            rs.getString("avenida"),
                            rs.getString("distrito"),
                            rs.getString("estado")
                    );

                    modelo.addRow(prov.mostrarDatos());
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al buscar proveedores: " + e.getMessage());
        }

        return modelo;
    }
    public DefaultComboBoxModel<Proveedor> listaproveedores ()
    {
        DefaultComboBoxModel<Proveedor> modeloprov = 
                new DefaultComboBoxModel<Proveedor>();
        String sql = "SELECT * FROM COMPRAS.PROVEEDOR WHERE estado ='ACTIVO'";
        try(Connection cn = conexion.getConnection();
         Statement st = cn.createStatement();
         ResultSet rs = st.executeQuery(sql))
         {
             while (rs.next())
             {
                Proveedor prov = new Proveedor(
                rs.getInt("cod_proveedor"),
                rs.getString("num_serie"),
                rs.getString("nom_empresa"),
                rs.getString("ruc"),
                rs.getString("telefono"),
                rs.getString("calle"),
                rs.getString("avenida"),
                rs.getString("distrito"),
                rs.getString("estado"));
                 if ("ACTIVO".equals(prov.getEstado()))
                 {
                     modeloprov.addElement(prov);
                 }
             }
         }catch(SQLException x)
         {
             JOptionPane.showMessageDialog(null,"Error al agregar un modelo al combo");
         }
            return modeloprov;
    }
    public Proveedor proveedor(Proveedor prov, String cargo) {

        boolean admin = "ADMINISTRADOR".equalsIgnoreCase(cargo);

        String sql = "SELECT * FROM COMPRAS.PROVEEDOR "
                + "WHERE num_serie = ?";

        if (!admin) {
            sql += " AND estado = 'ACTIVO'";
        }

        Proveedor proveedor = null;

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, prov.getNumserie());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    proveedor = new Proveedor(
                            rs.getInt("cod_proveedor"),
                            rs.getString("num_serie"),
                            rs.getString("nom_empresa"),
                            rs.getString("ruc"),
                            rs.getString("telefono"),
                            rs.getString("calle"),
                            rs.getString("avenida"),
                            rs.getString("distrito"),
                            rs.getString("estado")
                    );
                }
            }

        } catch (SQLException x) {
            JOptionPane.showMessageDialog(null,
                    "Error al buscar un proveedor existente: " + x.getMessage());
        }

        return proveedor;
    }
    public void modificarProveedor(Proveedor prov) throws SQLException
    {
        String sql = "UPDATE COMPRAS.PROVEEDOR SET "
                + " ruc = ? , nom_empresa = ? , telefono = ? ,"
                + " calle = ? , avenida = ? , distrito = ? "
                + " WHERE cod_proveedor = ? ";
        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, prov.getRuc());
            ps.setString(2, prov.getNomEmpresa());
            ps.setString(3, prov.getTelefono());
            ps.setString(4, prov.getCalle());
            ps.setString(5, prov.getAvenida());
            ps.setString(6, prov.getDistrito());
            ps.setInt(7, prov.getCodProveedor());
            ps.executeUpdate();
        }
    }
    public void cambiarEstadoProveedor(String numSerie) throws SQLException {

        String sql = "UPDATE COMPRAS.PROVEEDOR "
                + "SET estado = CASE "
                + "WHEN estado = 'ACTIVO' THEN 'INACTIVO' "
                + "WHEN estado = 'INACTIVO' THEN 'ACTIVO' "
                + "END "
                + "WHERE num_serie = ? "
                + "AND estado IN ('ACTIVO', 'INACTIVO')";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, numSerie);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró el proveedor o su estado no es válido.");
            }
        }
    }
}
