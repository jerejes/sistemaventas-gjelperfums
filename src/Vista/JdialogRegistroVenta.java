package Vista;

import com.toedter.calendar.JDateChooser;
import com.toedter.calendar.JYearChooser;
import dao.ClienteDAO;
import dao.EmpleadoDao;
import dao.ProductoDAO;
import dao.VentaDAO;
import java.awt.Color;
import java.awt.Component;
import java.awt.Container;
import java.time.LocalDate;
import java.time.ZoneId;
import javax.swing.JOptionPane;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Empleado;
import modelo.Producto;
import modelo.Venta;
import modelo.VentaProducto;
import render.Estilo;

public class JdialogRegistroVenta extends modelo.JdialogRedondeado {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(JdialogRegistroVenta.class.getName());
    
    DefaultTableModel modelotabla;
    private Venta venta = new Venta();
    private static final VentaDAO daoVenta = new VentaDAO();
    public static final ProductoDAO prodDao = new ProductoDAO();
    public static final EmpleadoDao empDao = new EmpleadoDao();
    public static final ClienteDAO daocli= new ClienteDAO();
    
    public JdialogRegistroVenta(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        Estilo.fondoJdatechose(txtfechaven);
        String[] titulos = {"N°serie", "Nombre", "Tipo", "Precio c/u", "Cantidad", "Sub Total"};
        modelotabla = new DefaultTableModel(null, titulos);
        actualizarTabla(modelotabla);
        cmbempleado.setModel(empDao.listarEmpleados());
        spncant.setModel(new SpinnerNumberModel(1, 1, 10000, 1));
        btnsalir.setIcon(icono("/imagenes/square-x (1).png", 20));
        btnagregar.setIcon(icono("/imagenes/plus.png", 20));
        btnquitar.setIcon(icono("/imagenes/trash.png", 20));
        btnlimpiar.setIcon(icono("/imagenes/Limpiar.png", 20));
        btnfinalizarcom.setIcon(icono("/imagenes/finalizarcompra.png", 20));
    }

    public void actualizarTabla(DefaultTableModel modelo) {
        tblregistroventa.setModel(modelo);
        Estilo.aplicar(tblregistroventa);
    }
    public javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnsalir = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        cmbtipopago = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtcliente = new javax.swing.JTextField();
        btnfinalizarcom = new javax.swing.JButton();
        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblregistroventa = new javax.swing.JTable();
        btnquitar = new javax.swing.JButton();
        btnlimpiar = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();
        txtproducto = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        spncant = new javax.swing.JSpinner();
        btnagregar = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtfechaven = new com.toedter.calendar.JDateChooser();
        cmbempleado = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setPreferredSize(new java.awt.Dimension(700, 890));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnsalir.setBackground(new java.awt.Color(255, 51, 51));
        btnsalir.setOpaque(true);
        btnsalir.addActionListener(this::btnsalirActionPerformed);
        jPanel1.add(btnsalir, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 0, 40, 36));

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 51, 102));
        jLabel1.setText(" NUEVA VENTA");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 21, 183, 59));

        jLabel3.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Tipo de Pago");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 180, -1, -1));

        jLabel4.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Empleado");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 100, -1, -1));

        cmbtipopago.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        cmbtipopago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "EFECTIVO", "TRANSFERENCIA" }));
        jPanel1.add(cmbtipopago, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 200, 180, 40));

        jLabel5.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Cliente");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, -1, -1));

        txtcliente.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        jPanel1.add(txtcliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 120, 177, 42));

        btnfinalizarcom.setBackground(new java.awt.Color(0, 102, 102));
        btnfinalizarcom.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        btnfinalizarcom.setForeground(new java.awt.Color(255, 255, 255));
        btnfinalizarcom.setText("Finalizar Venta");
        btnfinalizarcom.addActionListener(this::btnfinalizarcomActionPerformed);
        jPanel1.add(btnfinalizarcom, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 840, 160, 50));

        jTabbedPane1.setForeground(new java.awt.Color(255, 255, 255));
        jTabbedPane1.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N

        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        tblregistroventa.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblregistroventa);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 80, 600, -1));

        btnquitar.setBackground(new java.awt.Color(255, 51, 51));
        btnquitar.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        btnquitar.setForeground(new java.awt.Color(255, 255, 255));
        btnquitar.setText("Quitar");
        btnquitar.addActionListener(this::btnquitarActionPerformed);
        jPanel2.add(btnquitar, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 530, 110, 40));

        btnlimpiar.setBackground(new java.awt.Color(0, 102, 204));
        btnlimpiar.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        btnlimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnlimpiar.setText("Limpiar");
        jPanel2.add(btnlimpiar, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 530, 110, 40));

        jLabel6.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Producto");
        jPanel2.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, -1, -1));

        txtproducto.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        jPanel2.add(txtproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 30, 140, 42));

        jLabel2.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Cantidad");
        jPanel2.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 10, -1, -1));

        spncant.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        jPanel2.add(spncant, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 30, 130, 40));

        btnagregar.setBackground(new java.awt.Color(255, 51, 153));
        btnagregar.setFont(new java.awt.Font("Swis721 Cn BT", 0, 13)); // NOI18N
        btnagregar.setForeground(new java.awt.Color(255, 255, 255));
        btnagregar.setText("Agregar");
        btnagregar.addActionListener(this::btnagregarActionPerformed);
        jPanel2.add(btnagregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(500, 530, 120, 40));

        jLabel7.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Total:");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 540, 40, 20));

        jTabbedPane1.addTab("Productos", jPanel2);

        jPanel1.add(jTabbedPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 220, 650, 610));

        jLabel8.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText("Fecha Compra");
        jLabel8.setToolTipText("");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, -1, -1));

        txtfechaven.setBackground(new java.awt.Color(204, 204, 204));
        txtfechaven.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(txtfechaven, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 120, 140, 40));

        jPanel1.add(cmbempleado, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 120, 180, 40));

        getContentPane().add(jPanel1, java.awt.BorderLayout.LINE_START);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnsalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnsalirActionPerformed
        int r = JOptionPane.showConfirmDialog(this,
                "¿Cerrar sin guardar la venta?", "Confirmar",
                JOptionPane.YES_NO_OPTION);
        if (r == JOptionPane.YES_OPTION) {
            dispose();
        }
    }//GEN-LAST:event_btnsalirActionPerformed

    private void btnagregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarActionPerformed
            
       String producto = txtproducto.getText().trim();
        
       if (producto.isEmpty()) 
        {
            JOptionPane.showMessageDialog(this, "Ingrese el nombre o número de serie del producto");
            txtproducto.requestFocus();
            return;
        }
        
        int cantidad = (int) spncant.getValue();
        
        Producto pro = prodDao.existefk(producto);
        
        if (pro == null) 
        {
            JOptionPane.showMessageDialog(this, "El producto " + producto + " no existe");
            txtproducto.requestFocus();
            return;
        }
        
        VentaProducto detalle = new VentaProducto(pro, cantidad);
        
        boolean agregado = venta.agregarProducto(detalle);
        if (!agregado) 
        {
            JOptionPane.showMessageDialog(this,
                    "Stock insuficiente para este producto",
                    "Aviso",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }
        
        actualizarTabla(venta.mostrar());
        limpiar();
    }//GEN-LAST:event_btnagregarActionPerformed
    public void limpiar() {
        txtproducto.setText("");
        spncant.setValue(1);
        txtproducto.requestFocus();
    }
    
    private void btnfinalizarcomActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnfinalizarcomActionPerformed
        if (venta.getListdetalleprod().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Agregue al menos un producto");
            return;
        }
        String textoCliente = txtcliente.getText().trim();
        if (textoCliente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese el DNI o número de serie del cliente");
            txtcliente.requestFocus();
            return;
        }
        Cliente cliente = daocli.existefk(textoCliente);
        if (cliente == null) {
            JOptionPane.showMessageDialog(this, "El cliente no existe");
            txtcliente.requestFocus();
            return;
        }
        if (cmbempleado.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un empleado");
            cmbempleado.requestFocus();
            return;
        }
        if (cmbtipopago.getSelectedItem() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione un tipo de pago");
            cmbtipopago.requestFocus();
            return;
        }
        if (txtfechaven.getDate() == null) {
            JOptionPane.showMessageDialog(this, "Seleccione una fecha de venta");
            txtfechaven.requestFocus();
            return;
        }
        int finalizar = JOptionPane.showConfirmDialog( this,"¿Seguro que desea finalizar la venta?",
                "Finalizar",JOptionPane.YES_NO_OPTION);
        if (finalizar == JOptionPane.YES_OPTION) {
            Empleado empleado = (Empleado) cmbempleado.getSelectedItem();
            String tipoPago = cmbtipopago.getSelectedItem().toString();
            LocalDate fechaVenta = txtfechaven.getDate().toInstant().atZone(ZoneId.systemDefault())
                    .toLocalDate();
            venta.setCliente(cliente);
            venta.setEmpleado(empleado);
            venta.setTipoPago(tipoPago);
            venta.setFechaventa(fechaVenta);
            venta.setEstado("COMPLETADO");
            boolean registrado = daoVenta.insertar(venta);
            if (registrado) {
                JOptionPane.showMessageDialog(this, "Venta registrada correctamente");
                PanelVen panel = (PanelVen) SwingUtilities.getAncestorOfClass(
                        PanelVen.class, this);

              dispose();
            } else {
                JOptionPane.showMessageDialog(this,"Error al registrar la venta","Error",
               JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnfinalizarcomActionPerformed

    private void btnquitarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnquitarActionPerformed
        int fila = tblregistroventa.getSelectedRow();

     if (fila == -1) {
         JOptionPane.showMessageDialog(this,
                 "Seleccione un producto de la tabla",
                 "Aviso",
                 JOptionPane.WARNING_MESSAGE);
         return;
     }

     int confirmar = JOptionPane.showConfirmDialog(this,
             "¿Está seguro de quitar este producto?",
             "Confirmar eliminación",
             JOptionPane.YES_NO_OPTION);

     if (confirmar == JOptionPane.YES_OPTION) {

         venta.eliminarProducto(fila);
         actualizarTabla(venta.mostrar());
         JOptionPane.showMessageDialog(this,
                 "Producto eliminado correctamente");
     }
    }//GEN-LAST:event_btnquitarActionPerformed
    public static void main(String args[]) {
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                JdialogRegistroVenta dialog = new JdialogRegistroVenta(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnagregar;
    private javax.swing.JButton btnfinalizarcom;
    private javax.swing.JButton btnlimpiar;
    private javax.swing.JButton btnquitar;
    private javax.swing.JButton btnsalir;
    private javax.swing.JComboBox<Empleado> cmbempleado;
    private javax.swing.JComboBox<String> cmbtipopago;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JSpinner spncant;
    private javax.swing.JTable tblregistroventa;
    private javax.swing.JTextField txtcliente;
    private com.toedter.calendar.JDateChooser txtfechaven;
    private javax.swing.JTextField txtproducto;
    // End of variables declaration//GEN-END:variables
}

