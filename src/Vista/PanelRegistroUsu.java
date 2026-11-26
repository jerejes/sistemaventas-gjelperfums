package Vista;
import dao.EmpleadoDao;
import dao.UsuariDAO;
import java.sql.SQLException;
import javax.swing.JCheckBox;
import javax.swing.JOptionPane;
import modelo.*;
public class PanelRegistroUsu extends JdialogRedondeado {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PanelRegistroUsu.class.getName());
    private static final EmpleadoDao empdao = new EmpleadoDao (); 
    private boolean modificar = false;
    private int codUsuario;
    public PanelRegistroUsu(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        cmbEmpleado.setModel(empdao.cmbEmpSinUsu());
        btnsalir.setIcon(icono("/imagenes/square-x (1).png", 30));
        btnGuardar.setIcon(icono("/imagenes/finalizarcompra.png", 20));
        cmbEmpleado.addActionListener(e -> mostrarCargo());
        mostrarCargo();
    }
    private void mostrarCargo() {
        Empleado sel = (Empleado) cmbEmpleado.getSelectedItem();
        txtcargo.setText(sel == null ? "" : sel.getCargo());
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        cmbEmpleado = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        txtRepetir = new javax.swing.JPasswordField();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtContraseña = new javax.swing.JPasswordField();
        btnGuardar = new javax.swing.JButton();
        txtcargo = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnsalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setMinimumSize(new java.awt.Dimension(300, 340));
        setModal(true);
        setUndecorated(true);

        jPanel1.setBackground(new java.awt.Color(0, 0, 0));
        jPanel1.setMinimumSize(new java.awt.Dimension(300, 450));
        jPanel1.setPreferredSize(new java.awt.Dimension(400, 530));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setLayout(new java.awt.BorderLayout());
        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 429, -1));

        jLabel3.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 0, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("NUEVO USUARIO");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 30, -1, 30));

        jLabel1.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("Empleado");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, -1, 20));

        cmbEmpleado.setBackground(new java.awt.Color(255, 255, 255));
        cmbEmpleado.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(cmbEmpleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 160, 360, 40));

        jLabel2.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Cargo");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 210, -1, 20));

        txtUsuario.setBackground(new java.awt.Color(255, 255, 255));
        txtUsuario.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 310, 360, 40));

        jLabel4.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Repetir Contraseña");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 370, -1, 20));

        txtRepetir.setBackground(new java.awt.Color(255, 255, 255));
        txtRepetir.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(txtRepetir, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 390, 170, 50));

        jLabel5.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("crea el acceso para un empleado que aún no tiene usuario");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 70, -1, 20));

        jLabel6.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Contraseña");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 370, -1, 20));

        txtContraseña.setBackground(new java.awt.Color(255, 255, 255));
        txtContraseña.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(txtContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 390, 180, 50));

        btnGuardar.setBackground(new java.awt.Color(255, 51, 51));
        btnGuardar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(this::btnGuardarActionPerformed);
        jPanel1.add(btnGuardar, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 480, 140, 50));

        txtcargo.setEditable(false);
        txtcargo.setBackground(new java.awt.Color(255, 255, 255));
        txtcargo.setForeground(new java.awt.Color(0, 0, 0));
        jPanel1.add(txtcargo, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 360, 40));

        jLabel7.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Nombre De Usuario");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 290, -1, 20));

        btnsalir.setBackground(new java.awt.Color(0, 0, 0));
        btnsalir.setOpaque(true);
        btnsalir.addActionListener(this::btnsalirActionPerformed);
        jPanel1.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 0, 40, 30));

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents
    public javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        int rpta = JOptionPane.showConfirmDialog(this,
                "¿Cerrar sin crear el usuario?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (rpta == JOptionPane.YES_OPTION) {
            dispose();
        }
    }//GEN-LAST:event_btnsalirActionPerformed
    public void activarModificacion(int codUsu, String nomUsuario, Empleado emp) {
        modificar = true;
        codUsuario = codUsu;
        jLabel3.setText("MODIFICAR USUARIO");
        jLabel5.setText("modifica el acceso del empleado");
        jLabel6.setText("Nueva contraseña (opcional)");
        cmbEmpleado.setModel(new javax.swing.DefaultComboBoxModel<>(new Empleado[]{emp}));
        cmbEmpleado.setEnabled(false);
        txtUsuario.setText(nomUsuario);
        mostrarCargo();
    }
    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        Empleado emp = (Empleado) cmbEmpleado.getSelectedItem();
        if (emp == null) {
            JOptionPane.showMessageDialog(this, "No hay empleados sin usuario.");
            return;
        }

        String nomUsuario = txtUsuario.getText().trim();
        String contrasena = new String(txtContraseña.getPassword());
        String repetir = new String(txtRepetir.getPassword());

        if (nomUsuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba el nombre de usuario.");
            return;
        }
        boolean hayClave = !contrasena.isEmpty() || !repetir.isEmpty();
        if (!modificar || hayClave) {
            if (contrasena.length() < 6) {
                JOptionPane.showMessageDialog(this, "La contraseña debe tener al menos 6 caracteres.");
                return;
            }
            if (!contrasena.equals(repetir)) {
                JOptionPane.showMessageDialog(this, "Las contraseñas no coinciden.");
                return;
            }
        }

        try {
            UsuariDAO dao = new UsuariDAO();
            if (!modificar) {
                String existe = dao.existeUsuario(nomUsuario, emp.getCodPersona());
                if (existe.equals("usuario")) {
                    JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya existe.");
                    return;
                } else if (existe.equals("empleado")) {
                    JOptionPane.showMessageDialog(this, "Ese empleado ya tiene un usuario.");
                    return;
                }
                Usuario us = new Usuario();
                us.setNomUsuario(nomUsuario);
                us.setEmpleado(emp);
                dao.agregarUsuario(us, contrasena);
                JOptionPane.showMessageDialog(this, "Usuario registrado correctamente.");
            } else {
                if (dao.existeNombre(nomUsuario, codUsuario)) {
                    JOptionPane.showMessageDialog(this, "Ese nombre de usuario ya existe.");
                    return;
                }
                dao.modificarUsuario(codUsuario, nomUsuario,contrasena);
                JOptionPane.showMessageDialog(this, "Usuario modificado correctamente.");
            }
            dispose();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar usuario: " + e.getMessage());
        }
    }//GEN-LAST:event_btnGuardarActionPerformed
  

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JComboBox<Empleado> cmbEmpleado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPasswordField txtContraseña;
    private javax.swing.JPasswordField txtRepetir;
    private javax.swing.JTextField txtUsuario;
    private javax.swing.JTextField txtcargo;
    // End of variables declaration//GEN-END:variables
}
