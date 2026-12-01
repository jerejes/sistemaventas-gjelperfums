package Vista;

import dao.VentaDAO;
import javax.swing.JOptionPane;
import modelo.Venta;
import render.Estilo;
import reportes.reportePDF;

public class PanelVen extends javax.swing.JPanel {
   public static final VentaDAO ventdao = new VentaDAO();
    public PanelVen() {
        initComponents();
        actualizarTabla();
        btnbuscar.setIcon(icono("/imagenes/search.png", 20));
        btndetalle.setIcon(icono("/imagenes/detalle.png", 20));
        btnagregar.setIcon(icono("/imagenes/plus.png", 20));
        btnanular.setIcon(icono("/imagenes/anular.png", 20));

    }
    public void actualizarTabla() {
        txtbuscarventa.setText("");
        tblmostrarventas.setModel(ventdao.buscarVenta(""));
        Estilo.aplicar(tblmostrarventas);
        btnanular.setText("Anular");
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnbuscar = new javax.swing.JButton();
        btndetalle = new javax.swing.JButton();
        btnagregar = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtbuscarventa = new javax.swing.JTextField();
        jPanel6 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnanular = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblmostrarventas = new javax.swing.JTable();
        jPanel5 = new javax.swing.JPanel();

        setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(0, 102, 102));
        jLabel1.setText(" GESTION DE VENTAS");
        jPanel1.add(jLabel1, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(400, 10));

        btnbuscar.setBackground(new java.awt.Color(0, 102, 255));
        btnbuscar.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnbuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnbuscar.setText("Buscar ");
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);

        btndetalle.setBackground(new java.awt.Color(255, 51, 102));
        btndetalle.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btndetalle.setForeground(new java.awt.Color(255, 255, 255));
        btndetalle.setText("Detalle");
        btndetalle.addActionListener(this::btndetalleActionPerformed);

        btnagregar.setBackground(new java.awt.Color(0, 102, 102));
        btnagregar.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnagregar.setForeground(new java.awt.Color(255, 255, 255));
        btnagregar.setText(" Agregar");
        btnagregar.setPreferredSize(new java.awt.Dimension(112, 26));
        btnagregar.addActionListener(this::btnagregarActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(btnbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btndetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 128, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnagregar, javax.swing.GroupLayout.PREFERRED_SIZE, 129, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(19, Short.MAX_VALUE)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btndetalle, javax.swing.GroupLayout.PREFERRED_SIZE, 41, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnagregar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jPanel1.add(jPanel3, java.awt.BorderLayout.LINE_END);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.BorderLayout());

        jLabel2.setFont(new java.awt.Font("Verdana Pro Cond", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("  Buscar Por Codigo | Numero de serie");
        jPanel4.add(jLabel2, java.awt.BorderLayout.PAGE_START);

        txtbuscarventa.setBackground(new java.awt.Color(255, 255, 255));
        txtbuscarventa.setForeground(new java.awt.Color(0, 0, 0));
        txtbuscarventa.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        txtbuscarventa.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel4.add(txtbuscarventa, java.awt.BorderLayout.CENTER);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel6.setPreferredSize(new java.awt.Dimension(6, 10));

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 50, Short.MAX_VALUE)
        );

        jPanel4.add(jPanel6, java.awt.BorderLayout.LINE_START);

        jPanel1.add(jPanel4, java.awt.BorderLayout.CENTER);

        add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.BorderLayout());

        btnanular.setBackground(new java.awt.Color(255, 51, 51));
        btnanular.setFont(new java.awt.Font("Segoe UI Symbol", 1, 14)); // NOI18N
        btnanular.setForeground(new java.awt.Color(255, 255, 255));
        btnanular.setText("Anular");
        btnanular.setPreferredSize(new java.awt.Dimension(112, 39));
        btnanular.addActionListener(this::btnanularActionPerformed);
        jPanel2.add(btnanular, java.awt.BorderLayout.LINE_END);

        add(jPanel2, java.awt.BorderLayout.PAGE_END);

        tblmostrarventas.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblmostrarventas);

        add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(6, 592));

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 6, Short.MAX_VALUE)
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 600, Short.MAX_VALUE)
        );

        add(jPanel5, java.awt.BorderLayout.LINE_START);
    }// </editor-fold>//GEN-END:initComponents
    private javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }

    private void btnagregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarActionPerformed
        java.awt.Frame parent = (java.awt.Frame) javax.swing.SwingUtilities.getWindowAncestor(this);
        JdialogRegistroVenta x = new JdialogRegistroVenta(parent, true);
        x.setSize(690, 900);
        x.setLocationRelativeTo(this);
        x.setVisible(true);
    }//GEN-LAST:event_btnagregarActionPerformed

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        tblmostrarventas.setModel(ventdao.buscarVenta(txtbuscarventa.getText()));
    }//GEN-LAST:event_btnbuscarActionPerformed

    private void btndetalleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btndetalleActionPerformed
    int fila = tblmostrarventas.getSelectedRow();   // nombre real de tu tabla
    if (fila == -1) {
        JOptionPane.showMessageDialog(this, "Seleccione una venta de la tabla.");
        return;
    }
    String numSerie = tblmostrarventas.getValueAt(fila, 0).toString();

     Venta venta = ventdao.detalle_Venta(numSerie);
    if (venta == null) {
        JOptionPane.showMessageDialog(this, "No se pudo cargar la venta.");
        return;
    }
    reportePDF.generarVenta(venta, "BOLETA DE VENTA");
    }//GEN-LAST:event_btndetalleActionPerformed

    private void btnanularActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnanularActionPerformed
        int fila = tblmostrarventas.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una venta.");
            return;
        }

        String numSerie = tblmostrarventas.getValueAt(fila, 0).toString();
        String estado = tblmostrarventas.getValueAt(fila, 2).toString();

        if (!estado.equals("COMPLETADO")) {
            JOptionPane.showMessageDialog(this,
                    "Esta venta ya está anulada o no se puede anular.");
            return;
        }

        int opcion = JOptionPane.showConfirmDialog(
                this,
                "¿Está seguro de anular la venta " + numSerie + "?\n"
                + "Se devolverá el stock de sus productos.",
                "Confirmar anulación",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (opcion == JOptionPane.YES_OPTION) {

            if (ventdao.anularVenta(numSerie)) {

                JOptionPane.showMessageDialog(this, "Venta anulada correctamente.");
                actualizarTabla();

            }
        }
    }//GEN-LAST:event_btnanularActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnagregar;
    private javax.swing.JButton btnanular;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btndetalle;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JScrollPane jScrollPane1;
    public static javax.swing.JTable tblmostrarventas;
    private javax.swing.JTextField txtbuscarventa;
    // End of variables declaration//GEN-END:variables
}
