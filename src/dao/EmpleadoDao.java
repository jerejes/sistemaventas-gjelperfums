package dao;

import conexionSqlServer.conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import modelo.Empleado;

public class EmpleadoDao {
    private String siguienteSerie(Connection cn) throws SQLException {
        try (Statement st = cn.createStatement(); 
                ResultSet rs = st.executeQuery("SELECT COUNT(*) + 1 FROM RRHH.EMPLEADO")) {
            rs.next();
            return String.format("EMP%05d", rs.getInt(1));
        }
    }
    
    public DefaultComboBoxModel<Empleado>cmbEmpSinUsu()
    {
        DefaultComboBoxModel <Empleado> modelcmbemp= new DefaultComboBoxModel<Empleado>();
        String sql = "SELECT * FROM RRHH.VW_EMPLEADO_SIN_USUARIO";
        try (Connection cn = conexion.getConnection(); 
             Statement st = cn.createStatement();
             ResultSet rs = st.executeQuery(sql)) 
        {
            while(rs.next())
            {
                Empleado emp = new Empleado();
                emp.setCodPersona(rs.getInt("cod_empleado"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setCargo(rs.getString("cargo"));
                modelcmbemp.addElement(emp);
            }
            return modelcmbemp;
        }
        catch(SQLException s)
        {
            JOptionPane.showMessageDialog(null,"Error al obtener un empleado"
                    + "para el combobox de usuarios");
        }
        return modelcmbemp;
    }
    public String existe(Empleado emp)
    {
        String sql = "SELECT correo,dni,telefono FROM RRHH.EMPLEADO"
                + " WHERE correo = ?  OR dni =? OR telefono =?";
        try(Connection cn = conexion.getConnection();
              PreparedStatement ps = cn.prepareStatement(sql))
        {
            ps.setString(1,emp.getCorreo());
            ps.setString(2,emp.getDni());
            ps.setString(3,emp.getTelefono());
            try(ResultSet rs = ps.executeQuery())
            {
                if (rs.next())
                {
                    String correobd =rs.getString("correo");
                    String dnibd =rs.getString("dni");
                    String telefonobd =rs.getString("telefono");
                    if(correobd.equals(emp.getCorreo()))
                    {
                       return "correo";
                    }
                    else if (dnibd.equals(emp.getDni()))
                    {
                        return "dni";
                    }
                    else if (telefonobd.equals(emp.getTelefono()))
                    {
                        return "telefono";
                    }
                }
            }
        }
        catch(SQLException x)
        {
            JOptionPane.showMessageDialog(null,"Error al buscar un empleado existente"+x
            ,"Error",JOptionPane.ERROR_MESSAGE);
        }   
        return "vacio";
    }
            
    public void insertarEmpleado(Empleado emp) throws SQLException {
        String sql = "INSERT INTO RRHH.EMPLEADO"
                + "(num_serie, dni, correo, fecha_nac, nombre, apellido, "
                + "telefono, direccion, estado, fecha_ingreso, cargo, cod_emplesupervisor) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = conexion.getConnection()) {
            emp.setNumserie(siguienteSerie(cn));

            try (PreparedStatement ps = cn.prepareStatement(sql)) {
                ps.setString(1, emp.getNumserie());
                ps.setString(2, emp.getDni());
                ps.setString(3, emp.getCorreo());
                ps.setDate(4, java.sql.Date.valueOf(emp.getFechanac()));
                ps.setString(5, emp.getNombre());
                ps.setString(6, emp.getApellido());
                ps.setString(7, emp.getTelefono());
                ps.setString(8, emp.getDireccion());
                ps.setString(9, emp.getEstado());
                ps.setDate(10, java.sql.Date.valueOf(emp.getFechaIngreso()));
                ps.setString(11, emp.getCargo());

                if (emp.getSupervisor() == null) {
                    ps.setNull(12, java.sql.Types.INTEGER);
                } else {
                    ps.setInt(12, emp.getSupervisor().getCodPersona());
                }
                ps.executeUpdate();
            }
        }
    }
    public DefaultTableModel buscarEmpleado(String texto) {
        String[] titulos = {
            "N° Serie", "DNI", "Correo", "Nombre",
            "Apellido", "Teléfono", "Dirección",
            "Fecha de nacimiento", "Fecha de ingreso",
            "Cargo", "Supervisor", "Estado"
        };
        DefaultTableModel modelo = new DefaultTableModel(null, titulos);
        String sql = "SELECT * FROM RRHH.VW_EMPLEADO_SUPERVISOR";
        if (texto != null && !texto.isBlank()) {
            sql += " WHERE num_serie LIKE ? "
                    + "OR dni LIKE ? "
                    + "OR correo LIKE ? "
                    + "OR nombre LIKE ? "
                    + "OR apellido LIKE ? "
                    + "OR cargo LIKE ? "
                    + "OR nombre_supervisor LIKE ? "
                    + "OR apellido_supervisor LIKE ?";
        }
        sql += " ORDER BY cod_empleado";
        try (Connection cn = conexion.getConnection();
                PreparedStatement ps = cn.prepareStatement(sql)) {
            if (texto != null && !texto.isBlank()) {
                String buscar = "%" + texto.trim() + "%";
                for (int i = 1; i <= 8; i++) {
                    ps.setString(i, buscar);
                }
            }
            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    String supervisor = rs.getString("nombre_supervisor");

                    if (supervisor != null) 
                    {
                        supervisor += " " + rs.getString("apellido_supervisor");
                    } else 
                    {
                        supervisor = "Sin supervisor";
                    }
                    Object[] fila = {
                        rs.getString("num_serie"),
                        rs.getString("dni"),
                        rs.getString("correo"),
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("telefono"),
                        rs.getString("direccion"),
                        rs.getDate("fecha_nac"),
                        rs.getDate("fecha_ingreso"),
                        rs.getString("cargo"),
                        supervisor,
                        rs.getString("estado")
                    };
                    modelo.addRow(fila);
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "No se pudieron cargar los empleados.\n" + "Inténtelo nuevamente.\n" + e.getMessage(),
                    "Error al buscar empleados",
                    JOptionPane.ERROR_MESSAGE);
        }
        return modelo;
    }
    public DefaultComboBoxModel<Empleado> listarSupervisores() 
    {
        DefaultComboBoxModel<Empleado> modelo = new DefaultComboBoxModel<>();
        String sql = "SELECT cod_empleado, nombre, apellido FROM RRHH.EMPLEADO "
                + "WHERE cargo = 'Supervisor' AND estado = 'ACTIVO'";

        try (Connection cn = conexion.getConnection(); 
                Statement st = cn.createStatement(); ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Empleado e = new Empleado();
                e.setCodPersona(rs.getInt("cod_empleado"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                modelo.addElement(e);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
        return modelo;
    }
    
    public DefaultComboBoxModel<Empleado> listarEmpleados() {
        DefaultComboBoxModel<Empleado> modelo = new DefaultComboBoxModel<>();

        String sql = "SELECT cod_empleado, nombre, apellido FROM RRHH.EMPLEADO "
                + "WHERE estado = 'ACTIVO'";

        try (Connection cn = conexion.getConnection(); 
                Statement st = cn.createStatement(); 
                ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Empleado e = new Empleado();

                e.setCodPersona(rs.getInt("cod_empleado"));
                e.setNombre(rs.getString("nombre"));
                e.setApellido(rs.getString("apellido"));
                modelo.addElement(e);
            }
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(null, "Error: " + ex.getMessage());
        }
        return modelo;
    }
}
