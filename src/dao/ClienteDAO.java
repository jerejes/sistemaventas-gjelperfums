package dao;
import conexionSqlServer.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;

public class ClienteDAO {
    
    public Cliente existefk(String texto) 
    {
        if (texto == null || texto.trim().isEmpty()) {
            return null;
        }
        String sql = "SELECT cod_cliente, num_serie, dni, correo, nombre, "
                + "apellido, telefono, direccion, fecha_nac, estado "
                + "FROM VENTAS.CLIENTE "
                + "WHERE num_serie = ? OR dni = ?";
        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, texto.trim());
            ps.setString(2, texto.trim());
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Cliente cli = new Cliente(
                            rs.getInt("cod_cliente"),
                            rs.getString("dni"),
                            rs.getString("correo"),
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("telefono"),
                            rs.getString("direccion"),
                            rs.getDate("fecha_nac").toLocalDate(),
                            rs.getString("num_serie"),
                            rs.getString("estado")
                    );
                    return cli;
                }
            }
        } catch (SQLException x) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener cliente: " + x.getMessage());
        }
        return null;
    }
    private String siguienteSerie(Connection cn) throws SQLException {
        try (Statement st = cn.createStatement();
            ResultSet rs = st.executeQuery("SELECT COUNT(*) + 1 FROM VENTAS.CLIENTE")) {
            rs.next();
            return String.format("CLI%05d", rs.getInt(1));
        }
    }
    public void insertarCliente(Cliente cli) throws SQLException {
        String sql = "INSERT INTO VENTAS.CLIENTE "
                + "(num_serie, dni, correo, fecha_nac, nombre, apellido, "
                + "telefono, direccion, estado) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection cn = conexion.getConnection()) {
            cli.setNumserie(siguienteSerie(cn));
            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, cli.getNumserie());
                ps.setString(2, cli.getDni());
                ps.setString(3, cli.getCorreo());
                ps.setDate(4, java.sql.Date.valueOf(cli.getFechanac()));
                ps.setString(5, cli.getNombre());
                ps.setString(6, cli.getApellido());
                ps.setString(7, cli.getTelefono());
                ps.setString(8, cli.getDireccion());
                ps.setString(9, cli.getEstado());
                ps.executeUpdate();
            }
        }
    }
    public void modificarCliente(Cliente cli) throws SQLException
    {
        String sql = "UPDATE VENTAS.CLIENTE SET "
                + " dni = ? , correo = ? , fecha_nac = ? ,"
                + " nombre = ? , apellido = ? , telefono = ? , direccion = ? "
                + " WHERE cod_cliente = ? ";
        try(Connection cn = conexion.getConnection();
        PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, cli.getDni());
            ps.setString(2, cli.getCorreo());
            ps.setDate(3, java.sql.Date.valueOf(cli.getFechanac()));
            ps.setString(4, cli.getNombre());
            ps.setString(5, cli.getApellido());
            ps.setString(6, cli.getTelefono());
            ps.setString(7, cli.getDireccion());
            ps.setInt(8, cli.getCodPersona());
            ps.executeUpdate();
        }
    }
    
    public String existe(Cliente cli,int codigoper)
    {
    
    
    String sql = "SELECT dni, telefono, correo FROM VENTAS.CLIENTE"
            + " WHERE (correo=? OR dni=? OR telefono=?)";
    
    if(codigoper != 0)
    {
        sql += " AND cod_cliente <> ?"; 
    }
    
    try (Connection cn = conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {
         
        ps.setString(1, cli.getCorreo());
        ps.setString(2, cli.getDni());
        ps.setString(3, cli.getTelefono());
        if (codigoper != 0) 
        {
            ps.setInt(4, codigoper);
        }
        try (ResultSet rs = ps.executeQuery()) 
        {
            if (rs.next()) 
            {
                String dniBD = rs.getString("dni");
                String telfBD = rs.getString("telefono");
                String correoBD = rs.getString("correo");
                
                if (cli.getDni().equals(dniBD)) 
                {
                    return "dni";
                }
                if (cli.getTelefono().equals(telfBD)) 
                {
                    return "telefono";
                }
                if (cli.getCorreo().equalsIgnoreCase(correoBD)) 
                {
                    return "correo";
                }
            }
        }
    } catch (SQLException x) {
        JOptionPane.showMessageDialog(null, "Error al validar los datos duplicados: " + x.getMessage());
    }
    return "ninguno"; 
    }
    public DefaultTableModel buscarCliente(String texto, String cargo) {

        String[] titulos = {
            "N° Serie", "DNI", "Correo", "Nombre", "Apellido",
            "Teléfono", "Dirección", "Fecha de nacimiento", "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(null, titulos);

        boolean admin = "ADMINISTRADOR".equalsIgnoreCase(cargo);

        String sql = "SELECT * FROM VENTAS.CLIENTE";

        if (!admin) {
            sql += " WHERE estado = 'ACTIVO'";
        }

        boolean hayTexto = texto != null && !texto.isBlank();

        if (hayTexto) {
            sql += admin ? " WHERE " : " AND ";
            sql += "(num_serie LIKE ? OR dni LIKE ? OR correo LIKE ? "
                    + "OR nombre LIKE ? OR apellido LIKE ? OR telefono LIKE ?)";
        }

        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) 
        {

            if (hayTexto) {
                String buscar = "%" + texto.trim() + "%";

                for (int i = 1; i <= 6; i++) {
                    ps.setString(i, buscar);
                }
            }

            try (ResultSet rs = ps.executeQuery()) 
            {

              while (rs.next()) 
              {
                  Cliente cli = new Cliente(
                          rs.getString("dni"),
                          rs.getString("correo"),
                          rs.getString("nombre"),
                          rs.getString("apellido"),
                          rs.getString("telefono"),
                          rs.getString("direccion"),
                          rs.getDate("fecha_nac").toLocalDate(),
                          rs.getString("estado")
                  );
                cli.setNumserie(rs.getString("num_serie"));
                modelo.addRow(cli.mostrarDatos());
            }
           }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,"Error al buscar clientes: " 
                    + e.getMessage());
        }
        return modelo;
      }
    public void cambiarEstadoCliente(String numSerie) throws SQLException 
    {

        String sql = "UPDATE VENTAS.CLIENTE "
                + "SET estado = CASE "
                + "WHEN estado = 'ACTIVO' THEN 'INACTIVO' "
                + "ELSE 'ACTIVO' END "
                + "WHERE num_serie = ?";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, numSerie);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró el cliente.");
            }
        }
    }
}



