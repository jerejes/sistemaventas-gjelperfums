package dao;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import modelo.Inventario;
import conexionSqlServer.conexion;
import java.sql.PreparedStatement;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
public class InventarioDAO {
    
    public Inventario obtener() {
        String sql = "SELECT cod_inventario, nombre FROM INVENTARIO.INVENTARIO";
        try (Connection cn = conexion.getConnection();
                Statement st = cn.createStatement();
                ResultSet rs = st.executeQuery(sql)) {

            if (rs.next()) {
                return new Inventario(rs.getInt("cod_inventario"), rs.getString("nombre"));
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error al leer el inventario: " + ex.getMessage());
        }
        return null;
    }
    public DefaultTableModel listarProductos(String texto, boolean agotados) {

        String[] titulo = {
            "Serie", "Nombre", "Precio", "Stock", "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(null, titulo);

        String sql = "SELECT num_serie, nom_prod, precio_unidad, "
                + "stock_actual, estado "
                + "FROM CATALOGO.VW_PRODUCTO WHERE 1=1 ";

        if (texto != null && !texto.trim().isEmpty()) {
            sql += "AND (num_serie LIKE ? OR nom_prod LIKE ?) ";
        }

        if (agotados) {
            sql += "AND stock_actual = 0 ";
        }

        sql += "ORDER BY nom_prod";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            if (texto != null && !texto.trim().isEmpty()) {
                ps.setString(1, "%" + texto.trim() + "%");
                ps.setString(2, "%" + texto.trim() + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    modelo.addRow(new Object[]{
                        rs.getString("num_serie"),
                        rs.getString("nom_prod"),
                        rs.getDouble("precio_unidad"),
                        rs.getInt("stock_actual"),
                        rs.getString("estado")
                    });
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null,
                    "Error al listar inventario: " + ex.getMessage());
        }

        return modelo;
    }

}
