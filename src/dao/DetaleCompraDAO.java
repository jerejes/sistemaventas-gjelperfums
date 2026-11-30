package dao;
import java.sql.*;
import modelo.Compra;
import conexionSqlServer.conexion;
import javax.swing.JOptionPane;
import modelo.Producto;
import modelo.Proveedor;
import modelo.compraproducto;
public class DetaleCompraDAO 
{
    private static final String detallecompra = 
            "SELECT * FROM COMPRAS.VW_DETALLE_COMPRA ";
    private static final ProductoDAO prodDao = new  ProductoDAO();
    
    public Compra detalle_Compra(String num_serie)
    {
        if (num_serie == null || num_serie.isBlank()) {
            return null;
        }

        String sql = detallecompra + " WHERE num_serie = ?";
        Compra compra = null;

        try (Connection cn = conexion.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1, num_serie);

            try (ResultSet rs = ps.executeQuery())
            {
                while (rs.next())
                {
                    if (compra == null)
                    {
                        Proveedor prov = new Proveedor();
                        prov.setNomEmpresa(rs.getString("nom_empresa"));
                        prov.setRuc(rs.getString("ruc"));

                        compra = new Compra();
                        compra.setNumserie(rs.getString("num_serie"));
                        compra.setFechaCompra(rs.getDate("fecha_compra").toLocalDate());
                        compra.setTipoPago(rs.getString("tipo_pago"));
                        compra.setEstadoCompra(rs.getString("estado"));
                        compra.setProveedor(prov);
                    }
                    Producto pro = prodDao.obtenerProducto(rs.getString("serie_producto"));
                    compraproducto detalle = new compraproducto(compra, pro,
                    rs.getDouble("precio_compra"), rs.getInt("cantidad"));

                    compra.agregar(detalle);
                }
            }
        } catch (SQLException x) {
            JOptionPane.showMessageDialog(null,"Error al mostrar el detalle de la"
                    + " compra: " + x.getMessage());
        }
      return compra;
    }
}
