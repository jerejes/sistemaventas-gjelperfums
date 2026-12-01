package Vista;
import dao.InventarioDAO;
import javax.swing.JOptionPane;
import render.Estilo;
public class panelInventario extends javax.swing.JPanel {
    private final InventarioDAO invDao = new InventarioDAO();
    public panelInventario() {
        initComponents();
        actualizarTabla();
        jhkagotado.addActionListener(e -> actualizarTabla());
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel8 = new javax.swing.JLabel();
        btnBuscarInv = new javax.swing.JButton();
        txtbuscar = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblmostrar = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jhkagotado = new javax.swing.JCheckBox();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel8.setFont(new java.awt.Font("Verdana Pro Cond", 0, 13)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(0, 0, 0));
        jLabel8.setText(" Buscar Por Codigo | Numero de serie");
        add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, -1, -1));

        btnBuscarInv.setBackground(new java.awt.Color(0, 102, 204));
        btnBuscarInv.setFont(new java.awt.Font("Swis721 BlkCn BT", 0, 13)); // NOI18N
        btnBuscarInv.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarInv.setText("Buscar");
        btnBuscarInv.addActionListener(this::btnBuscarInvActionPerformed);
        add(btnBuscarInv, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 100, 120, 40));

        txtbuscar.setBackground(new java.awt.Color(255, 255, 255));
        txtbuscar.setForeground(new java.awt.Color(0, 0, 0));
        txtbuscar.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        add(txtbuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 100, 440, 40));

        tblmostrar.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane2.setViewportView(tblmostrar);

        add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 150, 880, 630));

        jLabel2.setFont(new java.awt.Font("Gill Sans MT Condensed", 0, 36)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 0, 102));
        jLabel2.setText("GESTION DE INVENTARIO");
        add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 30, -1, -1));

        jhkagotado.setFont(new java.awt.Font("Segoe UI Variable", 1, 14)); // NOI18N
        jhkagotado.setForeground(new java.awt.Color(255, 51, 0));
        jhkagotado.setText("Agotados");
        jhkagotado.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        add(jhkagotado, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 110, -1, -1));
    }// </editor-fold>//GEN-END:initComponents
    public void actualizarTabla() 
    {
    tblmostrar.setModel(invDao.listarProductos(txtbuscar.getText(),jhkagotado.isSelected()));
    Estilo.aplicar(tblmostrar);
    }
    private void btnBuscarInvActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarInvActionPerformed
        actualizarTabla();
    }//GEN-LAST:event_btnBuscarInvActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarInv;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JCheckBox jhkagotado;
    private javax.swing.JTable tblmostrar;
    private javax.swing.JTextField txtbuscar;
    // End of variables declaration//GEN-END:variables
}
