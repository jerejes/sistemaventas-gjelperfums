package dao;
import modelo.VentaProducto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.JOptionPane;
import modelo.Venta;
import conexionSqlServer.conexion;
import javax.swing.table.DefaultTableModel;
import modelo.Accesorio;
import modelo.Cliente;
import modelo.Empleado;
import modelo.Producto;
import modelo.seccion;
public class VentaDAO 
{
    public DefaultTableModel buscarVenta(String texto)
    {
    String[] titulos = 
    {
        "N° Serie", "Fecha de venta", "Estado", "Tipo de pago",
        "Cliente", "Vendedor"
    };

    DefaultTableModel modelo = new DefaultTableModel(null, titulos);
   
    String cargo = seccion.getUsuario().getEmpleado().getCargo();
    int codEmpleado = seccion.getUsuario().getEmpleado().getCodPersona();
    boolean admin = "ADMINISTRADOR".equals(cargo);
    boolean hayTexto = texto != null && !texto.isBlank();
    
    String sql = "SELECT * FROM VENTAS.VW_VENTAS_REGISTRADAS";

    if (!admin) 
    {
        sql += " WHERE cod_empleado = ?";
    }
    if (hayTexto) 
    {
        sql += (admin ? " WHERE" : " AND")
             + " (num_serie LIKE ?"
             + " OR nombre_cliente LIKE ?"
             + " OR apellido_cliente LIKE ?"
             + " OR (nombre_cliente + ' ' + apellido_cliente) LIKE ?"
             + " OR nombre_vendedor LIKE ?"
             + " OR apellido_vendedor LIKE ?"
             + " OR (nombre_vendedor + ' ' + apellido_vendedor) LIKE ?)";
    }

    sql += " ORDER BY cod_venta";

    try (Connection cn = conexion.getConnection();
         PreparedStatement ps = cn.prepareStatement(sql)) {
       
        int i = 1;
        if (!admin) 
        {
            ps.setInt(i++, codEmpleado);
        }

        if (hayTexto) {
            String buscar = "%" + texto.trim() + "%";
            for (int k = 0; k < 7; k++) {
                ps.setString(i++, buscar);
            }
        }

        try (ResultSet rs = ps.executeQuery()) 
        {
            while (rs.next()) {
                Object[] fila = {
                    rs.getString("num_serie"),
                    rs.getDate("fecha_venta"),
                    rs.getString("estado"),
                    rs.getString("tipo_pago"),
                    rs.getString("nombre_cliente") + " " + rs.getString("apellido_cliente"),
                    rs.getString("nombre_vendedor") + " " + rs.getString("apellido_vendedor")
                };
                modelo.addRow(fila);
            }
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null,
                "No se pudieron cargar las ventas.\nInténtelo nuevamente.\n" + e.getMessage(),
                "Error al buscar ventas",
                JOptionPane.ERROR_MESSAGE);
    }

    return modelo;
}
    public boolean  insertar(Venta ven)
    {
        try(Connection cn = conexion.getConnection())
        {
            cn.setAutoCommit(false);
            try
            {
                int codigo = insertVenta(cn,ven);
                ven.setCodventa(codigo);
                for (VentaProducto p : ven.getListdetalleprod())
                {
                    insertVentaProducto(cn, codigo, p);
                    restarStock(cn, p);
                }
                cn.commit();
                return true;
            }
            catch(SQLException x)
            {
                cn.rollback();
                throw x;
            }
        }
        catch (SQLException e) 
       {
            JOptionPane.showMessageDialog(null, "Error al guardar la compra: " + e.getMessage());
            return false;
       }
            
    }
    private void insertVentaProducto(Connection con,int codigoventa, VentaProducto prod) 
    {
        String sql = "INSERT INTO VENTAS.VENTA_PRODUCTO "
                + "(cod_producto, cod_venta, cantidad, precio_unitario, sub_total) "
                + "VALUES (?, ?, ?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql))
        {
            ps.setInt(1, prod.getProducto().getCodProducto());
            ps.setInt(2, codigoventa);
            ps.setInt(3,prod.getCantidad());
            ps.setDouble(4,prod.getPrecioUnitario());
            ps.setDouble(5,prod.getValorTotal());
            ps.executeUpdate();
        }catch(SQLException x)
        {
            JOptionPane.showMessageDialog(null,"Error al insertar compraproducto"+x.getMessage());
        }
     }
    private int insertVenta(Connection con, Venta vent)  {
        String sql = "INSERT INTO VENTAS.VENTA "
                + "(num_serie, fecha_venta, estado, tipo_pago, cod_cliente, cod_empleado) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try {
            vent.setNumserie(siguienteSerie(con));
            try (PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

                ps.setString(1, vent.getNumserie());
                ps.setDate(2, Date.valueOf(vent.getFechaventa()));
                ps.setString(3, vent.getEstado());
                ps.setString(4, vent.getTipoPago());
                ps.setInt(5, vent.getCliente().getCodPersona());
                ps.setInt(6, vent.getEmpleado().getCodPersona());

                ps.executeUpdate();

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) {
                        return rs.getInt(1);
                    }
                }

            }
        } catch (SQLException x) {
            JOptionPane.showMessageDialog(null,
                    "Error al insertar venta: " + x.getMessage());
        }
        return 0;
    }
    private String siguienteSerie(Connection cn) throws SQLException {
        try (Statement st = cn.createStatement(); 
                ResultSet rs = st.executeQuery("SELECT COUNT(*) + 1 FROM VENTAS.VENTA")) 
        {
            rs.next();
            return String.format("VT%05d", rs.getInt(1));
        }
    }
    private void restarStock(Connection cn, VentaProducto p) throws SQLException {
        String sql = "UPDATE CATALOGO.PRODUCTO "
                + "SET stock_actual = stock_actual - ? "
                + "WHERE cod_producto = ? AND stock_actual >= ?";
        try (PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setInt(1, p.getCantidad());
            ps.setInt(2, p.getProducto().getCodProducto());
            ps.setInt(3, p.getCantidad());
            int filas = ps.executeUpdate();
            if (filas == 0) 
            {
                throw new SQLException("Stock insuficiente para el producto: "
                        + p.getProducto().getNomProd());
            }
        }
    }
    private Venta obtenerDetalleVenta(Connection cn, String numSerie) throws SQLException 
    {

        String sql = "SELECT * FROM VENTAS.VW_DETALLE_VENTA WHERE num_serie = ?";
        Venta venta = null;

        try (PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, numSerie);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    if (venta == null) {

                        Cliente cli = new Cliente();
                        cli.setNombre(rs.getString("nombre_cliente"));
                        cli.setApellido(rs.getString("apellido_cliente"));
                        cli.setDni(rs.getString("dni_cliente"));

                        Empleado emp = new Empleado();
                        emp.setNombre(rs.getString("nombre_vendedor"));
                        emp.setApellido(rs.getString("apellido_vendedor"));

                        venta = new Venta();
                        venta.setCodventa(rs.getInt("cod_venta"));
                        venta.setNumserie(rs.getString("num_serie"));
                        venta.setFechaventa(rs.getDate("fecha_venta").toLocalDate());
                        venta.setEstado(rs.getString("estado"));
                        venta.setTipoPago(rs.getString("tipo_pago"));
                        venta.setCliente(cli);
                        venta.setEmpleado(emp);
                    }

                    Producto pro = new Accesorio();
                    pro.setCodProducto(rs.getInt("cod_producto"));
                    pro.setNumSerie(rs.getString("serie_producto"));
                    pro.setNomProd(rs.getString("nom_prod"));

                    venta.getListdetalleprod().add(
                            new VentaProducto(
                                    pro,
                                    venta,
                                    rs.getInt("cantidad"),
                                    rs.getDouble("precio_unitario")
                            )
                    );
                }
            }
        }

        return venta;
    }
    public Venta detalle_Venta(String numSerie) {

        if (numSerie == null || numSerie.isBlank()) {
            return null;
        }

        try (Connection cn = conexion.getConnection()) {

            return obtenerDetalleVenta(cn, numSerie);

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Error al mostrar el detalle de la venta: " + e.getMessage());

            return null;
        }
    }
    public boolean anularVenta(String numSerie) {

        if (numSerie == null || numSerie.isBlank()) {
            return false;
        }

        String sql = "UPDATE VENTAS.VENTA "
                + "SET estado = 'ANULADO' "
                + "WHERE num_serie = ? AND estado = 'COMPLETADO'";

        try (Connection cn = conexion.getConnection()) {

            cn.setAutoCommit(false);

            try {

                // 1. Obtener el detalle usando la misma conexión
                Venta venta = obtenerDetalleVenta(cn, numSerie);

                if (venta == null) {
                    throw new SQLException("No se encontró la venta.");
                }

                if (!"COMPLETADO".equals(venta.getEstado())) {
                    throw new SQLException("La venta ya está anulada o no está completada.");
                }

                // 2. Cambiar el estado de la venta
                try (PreparedStatement ps = cn.prepareStatement(sql)) {

                    ps.setString(1, numSerie);

                    if (ps.executeUpdate() == 0) {
                        throw new SQLException("No se pudo anular la venta.");
                    }
                }

                String devolverStock = "UPDATE CATALOGO.PRODUCTO "
                        + "SET stock_actual = stock_actual + ? "
                        + "WHERE cod_producto = ?";

                try (PreparedStatement ps = cn.prepareStatement(devolverStock)) {

                    for (VentaProducto p : venta.getListdetalleprod()) {

                        ps.setInt(1, p.getCantidad());
                        ps.setInt(2, p.getProducto().getCodProducto());
                        ps.addBatch();
                    }

                    int[] resultados = ps.executeBatch();

                    for (int resultado : resultados) {
                        if (resultado == 0 || resultado == Statement.EXECUTE_FAILED) 
                        {
                            throw new SQLException("No se pudo devolver el stock de un producto.");
                        }
                    }
                }
                cn.commit();
                return true;

            } catch (SQLException e) {

                cn.rollback();
                throw e;
            }

        } catch (SQLException e) {

            JOptionPane.showMessageDialog(null,
                    "Error al anular la venta: " + e.getMessage());

            return false;
        }
    }
}

