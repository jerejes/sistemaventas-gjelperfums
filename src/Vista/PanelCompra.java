package Vista;

import dao.CompraDAO;
import dao.DetaleCompraDAO;
import java.awt.Frame;
import javax.swing.JOptionPane;
import render.Estilo;
import javax.swing.SwingUtilities;
import modelo.Compra;
import reportes.reportePDF;
import static reportes.reportePDF.generarCompra;
public class PanelCompra extends javax.swing.JPanel {
    private static final CompraDAO comdao = new CompraDAO();
    private static final DetaleCompraDAO detalleDao = new DetaleCompraDAO();
    public PanelCompra() {
        initComponents();
        actualizarTabla();
        btnEliminar.setIcon(icono("/imagenes/trash.png", 20));
        btnBuscarCompra.setIcon(icono("/imagenes/search.png", 20));
        btnNuevaCompra.setIcon(icono("/imagenes/plus.png", 30));
        btndetalle.setIcon(icono("/imagenes/detalle.png", 20));

    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        btnBuscarCompra = new javax.swing.JButton();
        btnNuevaCompra = new javax.swing.JButton();
        btndetalle = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        txtbuscarcompra = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblgestioncompras = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnEliminar = new javax.swing.JButton();
        jPanel6 = new javax.swing.JPanel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 102));
        jLabel1.setText(" GESTION DE COMPRAS");
        jPanel1.add(jLabel1, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.BorderLayout());

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        btnBuscarCompra.setBackground(new java.awt.Color(0, 102, 255));
        btnBuscarCompra.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnBuscarCompra.setForeground(new java.awt.Color(255, 255, 255));
        btnBuscarCompra.setText("Buscar ");
        btnBuscarCompra.setPreferredSize(new java.awt.Dimension(115, 26));
        btnBuscarCompra.addActionListener(this::btnBuscarCompraActionPerformed);
        jPanel5.add(btnBuscarCompra, java.awt.BorderLayout.LINE_START);

        btnNuevaCompra.setBackground(new java.awt.Color(0, 102, 102));
        btnNuevaCompra.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnNuevaCompra.setForeground(new java.awt.Color(255, 255, 255));
        btnNuevaCompra.setText(" Compra");
        btnNuevaCompra.setMinimumSize(new java.awt.Dimension(142, 10));
        btnNuevaCompra.setPreferredSize(new java.awt.Dimension(130, 12));
        btnNuevaCompra.addActionListener(this::btnNuevaCompraActionPerformed);
        jPanel5.add(btnNuevaCompra, java.awt.BorderLayout.LINE_END);

        btndetalle.setBackground(new java.awt.Color(255, 51, 102));
        btndetalle.setText("Detalle");
        btndetalle.setPreferredSize(new java.awt.Dimension(110, 30));
        btndetalle.addActionListener(this::btndetalleActionPerformed);
        jPanel5.add(btndetalle, java.awt.BorderLayout.CENTER);

        jPanel3.add(jPanel5, java.awt.BorderLayout.LINE_END);

        jLabel3.setBackground(new java.awt.Color(255, 255, 255));
        jLabel3.setFont(new java.awt.Font("Verdana Pro Cond", 0, 13)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("  Buscar Por Codigo | Numero de serie");
        jLabel3.setToolTipText("");
        jLabel3.setMinimumSize(new java.awt.Dimension(200, 18));
        jPanel3.add(jLabel3, java.awt.BorderLayout.PAGE_START);

        txtbuscarcompra.setBackground(new java.awt.Color(255, 255, 255));
        txtbuscarcompra.setForeground(new java.awt.Color(0, 0, 0));
        txtbuscarcompra.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        txtbuscarcompra.setPreferredSize(new java.awt.Dimension(20, 50));
        txtbuscarcompra.addActionListener(this::txtbuscarcompraActionPerformed);
        jPanel3.add(txtbuscarcompra, java.awt.BorderLayout.CENTER);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(6, 10));

        javax.swing.GroupLayout jPanel7Layout = new javax.swing.GroupLayout(jPanel7);
        jPanel7.setLayout(jPanel7Layout);
        jPanel7Layout.setHorizontalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel7Layout.setVerticalGroup(
            jPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel3.add(jPanel7, java.awt.BorderLayout.LINE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setMinimumSize(new java.awt.Dimension(300, 0));
        jPanel4.setPreferredSize(new java.awt.Dimension(300, 4));
        jPanel4.setRequestFocusEnabled(false);
        jPanel4.setLayout(new java.awt.BorderLayout());
        jPanel3.add(jPanel4, java.awt.BorderLayout.PAGE_END);

        jPanel1.add(jPanel3, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        tblgestioncompras.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblgestioncompras);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(1033, 40));
        jPanel2.setLayout(new java.awt.BorderLayout());

        btnEliminar.setBackground(new java.awt.Color(255, 51, 51));
        btnEliminar.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);
        jPanel2.add(btnEliminar, java.awt.BorderLayout.LINE_END);

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(6, 637));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 624, Short.MAX_VALUE)
        );

        add(jPanel6, java.awt.BorderLayout.LINE_START);
    }// </editor-fold>//GEN-END:initComponents
    public void actualizarTabla() 
    {
    txtbuscarcompra.setText("");
    tblgestioncompras.setModel(comdao.comprasrealizadas(""));
    Estilo.aplicar(tblgestioncompras);
    }
    public  javax.swing.ImageIcon icono(String ruta, int tam) 
    {
    java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
    return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    
    private void txtbuscarcompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtbuscarcompraActionPerformed
    }//GEN-LAST:event_txtbuscarcompraActionPerformed

    private void btnNuevaCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevaCompraActionPerformed
        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        panelRegistroCompra P = new panelRegistroCompra(parent, true);
        P.setSize(620, 800);
        P.setLocationRelativeTo(this);
        P.setVisible(true);
    }//GEN-LAST:event_btnNuevaCompraActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        int fila = tblgestioncompras.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una compra de la tabla.");
            return;
        }
        String numSerie = tblgestioncompras.getValueAt(fila, 0).toString();

        int r = JOptionPane.showConfirmDialog(this,"¿Seguro que desea anular la compra " + numSerie + "?\n"
                + "Se descontará del stock lo que ingresó.",
                "Anular compra", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        if (comdao.anularCompra(numSerie)) {
            JOptionPane.showMessageDialog(this, "Compra anulada correctamente.");
            actualizarTabla();
        }
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnBuscarCompraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarCompraActionPerformed
        tblgestioncompras.setModel(comdao.comprasrealizadas(txtbuscarcompra.getText()));
    }//GEN-LAST:event_btnBuscarCompraActionPerformed

    private void btndetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndetalleActionPerformed
        int seleccion = tblgestioncompras.getSelectedRow();
        if (seleccion == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una compra para ver el detalle",
                    "Detalle", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        int aceptar = JOptionPane.showConfirmDialog(this,
                "¿Desea generar la boleta de esta compra?", "Detalle", JOptionPane.YES_NO_OPTION);
        if (aceptar == JOptionPane.YES_OPTION) {
            String num_serie = tblgestioncompras.getValueAt(seleccion, 0).toString();
            Compra compra = detalleDao.detalle_Compra(num_serie);
            if (compra == null) {
                JOptionPane.showMessageDialog(this, "No se pudo cargar la compra.");
                return;
            }
            generarCompra(compra, "BOLETA DE COMPRA DE PRODUCTOS");
        }
    }//GEN-LAST:event_btndetalleActionPerformed
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscarCompra;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnNuevaCompra;
    private javax.swing.JButton btndetalle;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    public static javax.swing.JTable tblgestioncompras;
    private javax.swing.JTextField txtbuscarcompra;
    // End of variables declaration//GEN-END:variables
}
