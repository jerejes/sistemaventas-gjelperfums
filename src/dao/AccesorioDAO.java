package dao;

import conexionSqlServer.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import modelo.Accesorio;

public class AccesorioDAO {
    public boolean buscarproducto(Accesorio asc) {
        return buscarproducto(asc, 0);
    }

    public boolean buscarproducto(Accesorio asc, int excluir) {
        String sql = "SELECT p.nom_prod "
                + "FROM CATALOGO.VW_PRODUCTO p "
                + "WHERE p.nom_prod = ? "
                + "AND p.material = ? "
                + "AND p.tipo_accesorio = ?";

        if (excluir != 0) {
            sql += " AND p.cod_producto <> ?";
        }

        try (Connection cn = conexion.getConnection();
             PreparedStatement st = cn.prepareStatement(sql)) {

            st.setString(1, asc.getNomProd());
            st.setString(2, asc.getMaterial());
            st.setString(3, asc.getTipoAccesorio());
            if (excluir != 0) {
                st.setInt(4, excluir);
            }

            try (ResultSet rs = st.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    null, "Error al buscar el producto: " + e.getMessage()
            );
        }
        return false;
    }
}
