package Vista;
import com.toedter.calendar.JDateChooser;
import dao.ClienteDAO;
import java.awt.Color;
import modelo.Cliente;
import java.time.ZoneId;
import java.sql.SQLException;
import javax.swing.JOptionPane;       
import javax.swing.JTextField;
import static javax.swing.SwingUtilities.getAncestorOfClass;
import java.time.LocalDate;
import java.util.Date;
public class PanelRegsitroClientes extends javax.swing.JPanel {
    
    private final ClienteDAO daocli = new ClienteDAO();
    private boolean modificarCli = false;
    private int codCliente ;

    public PanelRegsitroClientes() {
        initComponents();
        fondoJdatechoser(txtFecNacCliente);
        btnGuardarCliente.setIcon(icono("/imagenes/finalizarcompra.png", 20));
        btnLimpiarCliente.setIcon(icono("/imagenes/Limpiar.png", 20));
        btnCerrarCliente.setIcon(icono("/imagenes/logout.png", 20));
        
    }
    public javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new modelo.PanelRedondeado();
        txtDireccionCliente = new javax.swing.JTextField();
        txtNombreCliente = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtApellidoCliente = new javax.swing.JTextField();
        btnCerrarCliente = new javax.swing.JButton();
        btnGuardarCliente = new javax.swing.JButton();
        btnLimpiarCliente = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        txtCorreoCliente = new javax.swing.JTextField();
        txttelf = new javax.swing.JTextField();
        txtFecNacCliente = new com.toedter.calendar.JDateChooser();
        txtDniCliente = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        txtDireccionCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtDireccionCliente.setForeground(new java.awt.Color(40, 40, 40));
        txtDireccionCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        jPanel1.add(txtDireccionCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 451, 340, 48));

        txtNombreCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtNombreCliente.setForeground(new java.awt.Color(40, 40, 40));
        txtNombreCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        txtNombreCliente.setPreferredSize(new java.awt.Dimension(44, 18));
        jPanel1.add(txtNombreCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 237, 340, 47));

        jLabel1.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 1, 28)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 102));
        jLabel1.setText("NUEVO REGISTRO DE CLIENTE");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 50, -1, -1));

        jLabel2.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(40, 40, 40));
        jLabel2.setText("Nombre");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 218, -1, -1));

        jLabel3.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(40, 40, 40));
        jLabel3.setText("Fecha de Nacimiento");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(239, 359, -1, 20));

        jLabel4.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(40, 40, 40));
        jLabel4.setText("Dirección");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 432, -1, -1));

        jLabel5.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(40, 40, 40));
        jLabel5.setText("DNI");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 149, -1, -1));

        jLabel6.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(40, 40, 40));
        jLabel6.setText("Apellido");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 290, -1, -1));

        txtApellidoCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtApellidoCliente.setForeground(new java.awt.Color(40, 40, 40));
        txtApellidoCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        txtApellidoCliente.setPreferredSize(new java.awt.Dimension(44, 18));
        jPanel1.add(txtApellidoCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 309, 340, 44));

        btnCerrarCliente.setBackground(new java.awt.Color(255, 0, 0));
        btnCerrarCliente.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnCerrarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnCerrarCliente.addActionListener(this::btnCerrarClienteActionPerformed);
        jPanel1.add(btnCerrarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 2, 40, 35));

        btnGuardarCliente.setBackground(new java.awt.Color(0, 153, 153));
        btnGuardarCliente.setFont(new java.awt.Font("Square721 Cn BT", 1, 14)); // NOI18N
        btnGuardarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardarCliente.setText("Guardar");
        btnGuardarCliente.addActionListener(this::btnGuardarClienteActionPerformed);
        jPanel1.add(btnGuardarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 552, 150, 50));

        btnLimpiarCliente.setBackground(new java.awt.Color(0, 102, 204));
        btnLimpiarCliente.setFont(new java.awt.Font("Square721 Cn BT", 1, 14)); // NOI18N
        btnLimpiarCliente.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiarCliente.setText("Limpiar ");
        btnLimpiarCliente.setToolTipText("");
        btnLimpiarCliente.addActionListener(this::btnLimpiarClienteActionPerformed);
        jPanel1.add(btnLimpiarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(215, 552, 140, 50));

        jLabel13.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel13.setForeground(new java.awt.Color(40, 40, 40));
        jLabel13.setText("Teléfono");
        jPanel1.add(jLabel13, new org.netbeans.lib.awtextra.AbsoluteConstraints(209, 149, -1, -1));

        jLabel14.setFont(new java.awt.Font("Square721 Cn BT", 1, 13)); // NOI18N
        jLabel14.setForeground(new java.awt.Color(40, 40, 40));
        jLabel14.setText("Correo Electrónico");
        jPanel1.add(jLabel14, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 361, -1, -1));

        txtCorreoCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtCorreoCliente.setForeground(new java.awt.Color(40, 40, 40));
        txtCorreoCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        txtCorreoCliente.setMinimumSize(new java.awt.Dimension(30, 18));
        txtCorreoCliente.setPreferredSize(new java.awt.Dimension(44, 18));
        jPanel1.add(txtCorreoCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 381, 210, 45));

        txttelf.setBackground(new java.awt.Color(255, 255, 255));
        txttelf.setForeground(new java.awt.Color(40, 40, 40));
        txttelf.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        txttelf.setPreferredSize(new java.awt.Dimension(44, 18));
        jPanel1.add(txttelf, new org.netbeans.lib.awtextra.AbsoluteConstraints(209, 168, 150, 44));

        txtFecNacCliente.setBackground(new java.awt.Color(0, 102, 102));
        txtFecNacCliente.setForeground(new java.awt.Color(255, 255, 255));
        txtFecNacCliente.setOpaque(false);
        jPanel1.add(txtFecNacCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(239, 381, 122, 45));

        txtDniCliente.setBackground(new java.awt.Color(255, 255, 255));
        txtDniCliente.setForeground(new java.awt.Color(40, 40, 40));
        txtDniCliente.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 3, true));
        txtDniCliente.setPreferredSize(new java.awt.Dimension(44, 18));
        jPanel1.add(txtDniCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(19, 168, 178, 44));

        add(jPanel1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    public void activarModificacion(Cliente cli) 
    {
       modificarCli = true;
       codCliente = cli.getCodPersona();
       cargarCliente(cli);
    }

    public void activarRegistro() 
    {
        modificarCli = false;
    }
    
    public void cargarCliente(Cliente cli) 
    {
        txtNombreCliente.setText(cli.getNombre());
        txtApellidoCliente.setText(cli.getApellido());
        txtCorreoCliente.setText(cli.getCorreo());
        txtDireccionCliente.setText(cli.getDireccion());
        txtDniCliente.setText(cli.getDni());
        txttelf.setText(cli.getTelefono());

        Date fechaConvertida = java.sql.Date.valueOf(cli.getFechanac());
        txtFecNacCliente.setDate(fechaConvertida);
    }
    
    private void fondoJdatechoser(JDateChooser jd)
    {
        JTextField campo = (JTextField) jd.getDateEditor().getUiComponent();
        campo.setBackground(Color.WHITE);
        campo.setForeground(Color.red );
        campo.setCaretColor(Color.BLACK);
    }
    
    private void limpiarCampos() 
    {
        txtNombreCliente.setText("");
        txtApellidoCliente.setText("");
        txtDniCliente.setText("");
        txttelf.setText("");
        txtCorreoCliente.setText("");
        txtDireccionCliente.setText("");
        txtFecNacCliente.setDate(null);   
        txtNombreCliente.requestFocus(); 
    }
    
    private void btnCerrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarClienteActionPerformed
         int x = JOptionPane.showConfirmDialog(this, "¿Seguro que desea cerrar?", "CERRAR",
                JOptionPane.YES_NO_OPTION);
        if (x == JOptionPane.YES_OPTION) 
        {
            setVisible(false);
            limpiarCampos();
        }
    }//GEN-LAST:event_btnCerrarClienteActionPerformed
    private void btnGuardarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarClienteActionPerformed
        String dni = txtDniCliente.getText().trim();
        String correo = txtCorreoCliente.getText().trim();
        String nombre = txtNombreCliente.getText().trim();
        String apellido = txtApellidoCliente.getText().trim();
        String telefono = txttelf.getText().trim();
        String direccion = txtDireccionCliente.getText().trim();

        if (dni.isEmpty() || correo.isEmpty() || nombre.isEmpty()
                || apellido.isEmpty() || telefono.isEmpty()
                || direccion.isEmpty() || txtFecNacCliente.getDate() == null) {

            JOptionPane.showMessageDialog(this,
                    "Complete todos los campos obligatorios.",
                    "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        if ( !telefono.matches("\\d{9}"))
        {
            JOptionPane.showMessageDialog(null,"Corrija el número de teléfono debe tener 9 dígitos.");
            return;
        }
        if (!dni.matches("\\d{8}")) 
        {
         JOptionPane.showMessageDialog(this, "El DNI debe contener exactamente 8 dígitos numéricos.");
         return;
         }
        
        LocalDate fecha = txtFecNacCliente.getDate().toInstant().atZone(ZoneId.systemDefault())
                                         .toLocalDate();
        
        
        Cliente cli = new Cliente( dni,correo,nombre,apellido, telefono, direccion,fecha, "ACTIVO");
        
        try
        {
            
            int i = modificarCli ? codCliente : 0;
            
            String existe = daocli.existe(cli, i);

            if (existe.equals("dni")) 
            {
                JOptionPane.showMessageDialog(null, "Error el Dni ya existe");
                return;
            } 
            else if (existe.equals("telefono")) 
            {
                JOptionPane.showMessageDialog(null, "Error el Telefono ya existe");
                return;
            } 
            else if (existe.equals("correo")) 
            {
                JOptionPane.showMessageDialog(null, "Error el Correo ya existe");
                return;
            }
            
            if(!modificarCli)
            {
                daocli.insertarCliente(cli);
                JOptionPane.showMessageDialog(this,"Cliente registrado correctamente.");
            }
            else 
            {
                
                cli.setCodPersona(i);
                daocli.modificarCliente(cli);
                JOptionPane.showMessageDialog(this,"Cliente modificado correctamente.");
                activarRegistro();
            }
            limpiarCampos();
            PanelCliente panel = (PanelCliente) getAncestorOfClass(
                    PanelCliente.class, this);
            if (panel != null) {
                panel.actualizarTabla();
            }
            setVisible(false);
        }
        catch(SQLException e)
        {
         JOptionPane.showMessageDialog(this,"Error al registrar cliente: " + e.getMessage());
        }
    }//GEN-LAST:event_btnGuardarClienteActionPerformed

    private void btnLimpiarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarClienteActionPerformed
        int limpiar = JOptionPane.showConfirmDialog(this, "¿Seguro que desea Limpiar?", "Limpiar",
                JOptionPane.YES_NO_OPTION);
        if (limpiar == JOptionPane.YES_OPTION) {
            limpiarCampos();
        }
    }//GEN-LAST:event_btnLimpiarClienteActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCerrarCliente;
    private javax.swing.JButton btnGuardarCliente;
    private javax.swing.JButton btnLimpiarCliente;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JTextField txtApellidoCliente;
    private javax.swing.JTextField txtCorreoCliente;
    private javax.swing.JTextField txtDireccionCliente;
    private javax.swing.JTextField txtDniCliente;
    private com.toedter.calendar.JDateChooser txtFecNacCliente;
    private javax.swing.JTextField txtNombreCliente;
    private javax.swing.JTextField txttelf;
    // End of variables declaration//GEN-END:variables
}
