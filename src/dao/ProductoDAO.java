package dao;
import java.sql.*;
import javax.swing.JOptionPane;
import modelo.Accesorio;
import modelo.Perfume;
import modelo.Producto;
import conexionSqlServer.conexion;
import javax.swing.table.DefaultTableModel;
public class ProductoDAO 
{
    private static final String BASE_SQL =
            "SELECT * FROM CATALOGO.VW_PRODUCTO ";

    public DefaultTableModel buscarProducto(String texto, String cargo) {

        String[] titulo = {
            "Serie", "Nombre", "Tipo", "Precio",
            "Stock", "Detalle", "Estado"
        };

        DefaultTableModel modelo = new DefaultTableModel(null, titulo);

        String sql = BASE_SQL;
        boolean admin = "ADMINISTRADOR".equalsIgnoreCase(cargo);

        if (!admin) {
            sql += "WHERE estado = 'ACTIVO' ";
        }

        if (texto != null && !texto.trim().isEmpty()) {
            sql += (sql.contains("WHERE") ? "AND " : "WHERE ");
            sql += "(num_serie LIKE ? OR nom_prod LIKE ?) ";
        }

        sql += "ORDER BY cod_producto";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            if (texto != null && !texto.trim().isEmpty()) {
                ps.setString(1, "%" + texto.trim() + "%");
                ps.setString(2, "%" + texto.trim() + "%");
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Producto prod;

                    if (rs.getString("genero") != null) {
                        Perfume p = new Perfume();
                        p.setGenero(rs.getString("genero"));
                        p.setContMl(rs.getInt("cont_ml"));
                        prod = p;
                    } else {
                        Accesorio a = new Accesorio();
                        a.setTipoAccesorio(rs.getString("tipo_accesorio"));
                        a.setMaterial(rs.getString("material"));
                        prod = a;
                    }

                    prod.setCodProducto(rs.getInt("cod_producto"));
                    prod.setNumSerie(rs.getString("num_serie"));
                    prod.setNomProd(rs.getString("nom_prod"));
                    prod.setPrecioUnitario(rs.getDouble("precio_unidad"));
                    prod.setStockActual(rs.getInt("stock_actual"));
                    prod.setEstado(rs.getString("estado"));

                    modelo.addRow(prod.getDatosTabla());
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al buscar productos: " + e.getMessage());
        }

        return modelo;
    }
   private String siguienteSerie(Connection cn) throws SQLException {
        try (Statement st = cn.createStatement(); 
                ResultSet rs = st.executeQuery("SELECT COUNT(*) + 1 FROM catalogo.PRODUCTO")) 
        {
            rs.next();
            return String.format("PRO%05d", rs.getInt(1));
        }
    }  
   
    public boolean insertarProducto(Producto pr) 
  {
      try(Connection cn = conexion.getConnection())
      {
          cn.setAutoCommit(false);
          try
          {
              pr.setNumSerie(siguienteSerie(cn));
              int codigo = insertarbase(cn, pr);
              pr.setCodProducto(codigo);
              if (pr instanceof Perfume)
              {
                  insertarPerfume(cn,codigo,(Perfume) pr);
              }
              else
              {
                  insertarAccesorio(cn, codigo, (Accesorio) pr);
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
      catch(SQLException e )
      {
         JOptionPane.showMessageDialog(null, "Error al guardar el producto: " + e.getMessage());
         return false;
      }
  }
    private int insertarbase(Connection cn, Producto p) throws SQLException {

        String sql = "INSERT INTO CATALOGO.PRODUCTO "
                + "(nom_prod, precio_unidad, stock_actual, estado, num_serie, cod_inventario) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        try (PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, p.getNomProd());
            ps.setDouble(2, p.getPrecioUnitario());
            ps.setInt(3, p.getStockActual());
            ps.setString(4, "ACTIVO");
            ps.setString(5, p.getNumSerie());
            ps.setInt(6, p.getInventario().getCodInventario());

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                throw new SQLException("No se pudo obtener el código del producto.");
            }
        }
    }
    private void insertarPerfume(Connection cn, int cod, Perfume p) throws SQLException {
        String sql = "INSERT INTO catalogo.PERFUME VALUES (?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, p.getGenero());
            ps.setInt(2, p.getContMl());
            ps.setInt(3, cod);
            ps.executeUpdate();
        }
    }
    private void insertarAccesorio(Connection cn, int cod, Accesorio a) throws SQLException {
        String sql = "INSERT INTO catalogo.ACCESORIO VALUES (?, ?, ?)";
        try (PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setInt(1, cod);
            ps.setString(2, a.getTipoAccesorio());
            ps.setString(3, a.getMaterial());
            ps.executeUpdate();
        }
    }
    public Producto existefk(String texto, String cargo) {

        if (texto == null || texto.trim().isEmpty()) {
            return null;
        }

        boolean admin = "ADMINISTRADOR".equalsIgnoreCase(cargo);

        String sql = BASE_SQL
                + "WHERE (num_serie = ? OR nom_prod = ?) ";

        if (!admin) {
            sql += "AND estado = 'ACTIVO' ";
        }

        try (Connection cn = conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, texto.trim());
            ps.setString(2, texto.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Producto p;

                    if (rs.getString("genero") != null) {

                        Perfume perf = new Perfume();
                        perf.setGenero(rs.getString("genero"));
                        perf.setContMl(rs.getInt("cont_ml"));
                        p = perf;

                    } else {

                        Accesorio asc = new Accesorio();
                        asc.setTipoAccesorio(rs.getString("tipo_accesorio"));
                        asc.setMaterial(rs.getString("material"));
                        p = asc;
                    }

                    p.setCodProducto(rs.getInt("cod_producto"));
                    p.setNomProd(rs.getString("nom_prod"));
                    p.setNumSerie(rs.getString("num_serie"));
                    p.setStockActual(rs.getInt("stock_actual"));
                    p.setPrecioUnitario(rs.getDouble("precio_unidad"));
                    p.setEstado(rs.getString("estado"));

                    return p;
                }
            }

        } catch (SQLException x) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error al obtener producto: " + x.getMessage()
            );
        }

        return null;
    }
    public boolean modificarProducto(Producto p) {
    String sqlBase = "UPDATE CATALOGO.PRODUCTO SET nom_prod = ?, precio_unidad = ? "
            + "WHERE cod_producto = ?";
    String sqlPerfume = "UPDATE CATALOGO.PERFUME SET genero = ?, cont_ml = ? "
            + "WHERE cod_producto = ?";
    String sqlAcc = "UPDATE CATALOGO.ACCESORIO SET tipo_accesorio = ?, material = ? "
            + "WHERE cod_producto = ?";

    try (Connection cn = conexion.getConnection()) {
        cn.setAutoCommit(false);
        try {
            try (PreparedStatement ps = cn.prepareStatement(sqlBase)) {
                ps.setString(1, p.getNomProd());
                ps.setDouble(2, p.getPrecioUnitario());
                ps.setInt(3, p.getCodProducto());
                ps.executeUpdate();
            }
            if (p instanceof Perfume) {
                Perfume pf = (Perfume) p;
                try (PreparedStatement ps = cn.prepareStatement(sqlPerfume)) {
                    ps.setString(1, pf.getGenero());
                    ps.setInt(2, pf.getContMl());
                    ps.setInt(3, p.getCodProducto());
                    ps.executeUpdate();
                }
            } else {
                Accesorio a = (Accesorio) p;
                try (PreparedStatement ps = cn.prepareStatement(sqlAcc)) {
                    ps.setString(1, a.getTipoAccesorio());
                    ps.setString(2, a.getMaterial());
                    ps.setInt(3, p.getCodProducto());
                    ps.executeUpdate();
                }
            }
            cn.commit();
            return true;
        } catch (SQLException x) {
            cn.rollback();
            throw x;
        }
    } catch (SQLException x) {
        JOptionPane.showMessageDialog(null, "Error al modificar producto: " + x.getMessage());
        return false;
    }
}
    public void cambiarEstadoProducto(String numSerie) throws SQLException {

        String sql = "UPDATE CATALOGO.PRODUCTO "
                + "SET estado = CASE "
                + "WHEN estado = 'ACTIVO' THEN 'INACTIVO' "
                + "WHEN estado = 'INACTIVO' THEN 'ACTIVO' END "
                + "WHERE num_serie = ? "
                + "AND estado IN ('ACTIVO', 'INACTIVO')";

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, numSerie);

            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró el producto.");
            }
        }
    }
    public Producto obtenerProducto(String texto) {

        if (texto == null || texto.isBlank()) {
            return null;
        }

        String sql = BASE_SQL
                + "WHERE (num_serie = ? OR nom_prod = ?) "
                + "AND estado = 'ACTIVO'";

        Producto prod = null;

        try (Connection cn = conexion.getConnection(); PreparedStatement ps = cn.prepareStatement(sql)) {

            ps.setString(1, texto.trim());
            ps.setString(2, texto.trim());

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    if (rs.getString("genero") != null) {
                        Perfume p = new Perfume();
                        p.setGenero(rs.getString("genero"));
                        p.setContMl(rs.getInt("cont_ml"));
                        prod = p;

                    } else {
                        Accesorio a = new Accesorio();
                        a.setTipoAccesorio(rs.getString("tipo_accesorio"));
                        a.setMaterial(rs.getString("material"));
                        prod = a;
                    }

                    prod.setCodProducto(rs.getInt("cod_producto"));
                    prod.setNumSerie(rs.getString("num_serie"));
                    prod.setNomProd(rs.getString("nom_prod"));
                    prod.setPrecioUnitario(rs.getDouble("precio_unidad"));
                    prod.setStockActual(rs.getInt("stock_actual"));
                    prod.setEstado(rs.getString("estado"));
                }
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Error al obtener producto: " + e.getMessage());
        }

        return prod;
    }
}