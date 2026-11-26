package Vista;
import dao.UsuariDAO;
import java.awt.Frame;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import modelo.Usuario;
import modelo.seccion;
import render.Estilo;
public class panelUsuarios extends javax.swing.JPanel {
    private final UsuariDAO usuDao = new UsuariDAO();
  
    public panelUsuarios() {
        initComponents();
        Estilo.aplicar(tblmostrarUsu);
        btnbuscar.setIcon(icono("/imagenes/search.png", 20));
        btnagregar.setIcon(icono("/imagenes/plus.png", 20));
        btnmodificar.setIcon(icono("/imagenes/edit.png", 20));
        btneliminar.setIcon(icono("/imagenes/trash.png", 20));
        actualizarTabla();

    }
    public void actualizarTabla() {
        jTextField1.setText("");
        tblmostrarUsu.setModel(usuDao.buscarUsuario(""));
        Estilo.aplicar(tblmostrarUsu);
    }
    public javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jPanel11 = new javax.swing.JPanel();
        jPanel10 = new javax.swing.JPanel();
        jPanel12 = new javax.swing.JPanel();
        jPanel15 = new javax.swing.JPanel();
        jPanel13 = new javax.swing.JPanel();
        jPanel14 = new javax.swing.JPanel();
        btnmodificar = new javax.swing.JButton();
        jPanel16 = new javax.swing.JPanel();
        jPanel17 = new javax.swing.JPanel();
        btnagregar = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jTextField1 = new javax.swing.JTextField();
        jPanel7 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel8 = new javax.swing.JPanel();
        btnbuscar = new javax.swing.JButton();
        jPanel9 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btneliminar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblmostrarUsu = new javax.swing.JTable();
        jPanel6 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(255, 255, 255));
        setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setPreferredSize(new java.awt.Dimension(100, 500));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Gill Sans MT Ext Condensed Bold", 0, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 0, 102));
        jLabel1.setText("  GESTION DE USUARIOS");
        jPanel1.add(jLabel1, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setPreferredSize(new java.awt.Dimension(300, 70));
        jPanel4.setLayout(new java.awt.GridLayout(1, 3));

        jPanel11.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.setPreferredSize(new java.awt.Dimension(100, 50));
        jPanel11.setLayout(new java.awt.BorderLayout());

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setPreferredSize(new java.awt.Dimension(100, 15));
        jPanel11.add(jPanel10, java.awt.BorderLayout.PAGE_START);

        jPanel12.setBackground(new java.awt.Color(255, 255, 255));
        jPanel11.add(jPanel12, java.awt.BorderLayout.PAGE_END);

        jPanel15.setLayout(new java.awt.GridLayout(1, 0));

        jPanel13.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.setLayout(new java.awt.BorderLayout());

        jPanel14.setBackground(new java.awt.Color(255, 255, 255));
        jPanel13.add(jPanel14, java.awt.BorderLayout.LINE_START);

        btnmodificar.setBackground(new java.awt.Color(0, 153, 153));
        btnmodificar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        btnmodificar.setForeground(new java.awt.Color(255, 255, 255));
        btnmodificar.setText("Modificar");
        btnmodificar.setMinimumSize(new java.awt.Dimension(50, 24));
        btnmodificar.setPreferredSize(new java.awt.Dimension(70, 24));
        btnmodificar.addActionListener(this::btnmodificarActionPerformed);
        jPanel13.add(btnmodificar, java.awt.BorderLayout.CENTER);

        jPanel16.setBackground(new java.awt.Color(255, 255, 255));
        jPanel16.setPreferredSize(new java.awt.Dimension(145, 100));
        jPanel16.setLayout(new java.awt.BorderLayout());

        jPanel17.setBackground(new java.awt.Color(255, 255, 255));
        jPanel17.setPreferredSize(new java.awt.Dimension(8, 100));
        jPanel16.add(jPanel17, java.awt.BorderLayout.LINE_END);

        btnagregar.setBackground(new java.awt.Color(0, 102, 102));
        btnagregar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        btnagregar.setForeground(new java.awt.Color(255, 255, 255));
        btnagregar.setText("Agregar");
        btnagregar.setPreferredSize(new java.awt.Dimension(8, 100));
        btnagregar.addActionListener(this::btnagregarActionPerformed);
        jPanel16.add(btnagregar, java.awt.BorderLayout.CENTER);

        jPanel13.add(jPanel16, java.awt.BorderLayout.LINE_END);

        jPanel15.add(jPanel13);

        jPanel11.add(jPanel15, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel11);

        jPanel1.add(jPanel4, java.awt.BorderLayout.LINE_END);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setPreferredSize(new java.awt.Dimension(100, 30));
        jPanel5.setLayout(new java.awt.BorderLayout());

        jTextField1.setBackground(new java.awt.Color(255, 255, 255));
        jTextField1.setForeground(new java.awt.Color(0, 0, 0));
        jTextField1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        jTextField1.setOpaque(true);
        jTextField1.addActionListener(this::jTextField1ActionPerformed);
        jPanel5.add(jTextField1, java.awt.BorderLayout.CENTER);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setPreferredSize(new java.awt.Dimension(10, 30));
        jPanel5.add(jPanel7, java.awt.BorderLayout.LINE_START);

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("   Buscar por nombre de usuario");
        jLabel2.setOpaque(true);
        jPanel5.add(jLabel2, java.awt.BorderLayout.PAGE_START);

        jPanel8.setBackground(new java.awt.Color(0, 102, 255));
        jPanel8.setPreferredSize(new java.awt.Dimension(110, 100));

        btnbuscar.setBackground(new java.awt.Color(0, 102, 204));
        btnbuscar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        btnbuscar.setForeground(new java.awt.Color(255, 255, 255));
        btnbuscar.setText("Buscar");
        btnbuscar.setPreferredSize(new java.awt.Dimension(100, 35));
        btnbuscar.addActionListener(this::btnbuscarActionPerformed);
        jPanel8.add(btnbuscar);

        jPanel5.add(jPanel8, java.awt.BorderLayout.LINE_END);

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setPreferredSize(new java.awt.Dimension(100, 10));
        jPanel5.add(jPanel9, java.awt.BorderLayout.PAGE_END);

        jPanel1.add(jPanel5, java.awt.BorderLayout.CENTER);

        jPanel2.add(jPanel1, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setPreferredSize(new java.awt.Dimension(100, 43));
        jPanel3.setLayout(new java.awt.BorderLayout());

        btneliminar.setBackground(new java.awt.Color(255, 51, 51));
        btneliminar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 13)); // NOI18N
        btneliminar.setForeground(new java.awt.Color(255, 255, 255));
        btneliminar.setText("Eliminar");
        btneliminar.setPreferredSize(new java.awt.Dimension(120, 24));
        btneliminar.addActionListener(this::btneliminarActionPerformed);
        jPanel3.add(btneliminar, java.awt.BorderLayout.LINE_END);

        jPanel2.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        tblmostrarUsu.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tblmostrarUsu);

        jPanel2.add(jScrollPane1, java.awt.BorderLayout.CENTER);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.add(jPanel6, java.awt.BorderLayout.LINE_START);

        add(jPanel2, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed

    private void btnbuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarActionPerformed
        tblmostrarUsu.setModel(usuDao.buscarUsuario(jTextField1.getText()));
        Estilo.aplicar(tblmostrarUsu);
    }//GEN-LAST:event_btnbuscarActionPerformed

    private void btnagregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarActionPerformed
        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        PanelRegistroUsu p = new PanelRegistroUsu(parent, true);
        p.setLocationRelativeTo(this);
        p.setSize(376, 580);
        p.setVisible(true);       // modal: el código sigue cuando se cierra
        actualizarTabla();
        
    }//GEN-LAST:event_btnagregarActionPerformed

    private void btnmodificarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmodificarActionPerformed
        // TODO add your handling code here:
        int fila = tblmostrarUsu.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla.");
            return;
        }
        String nomUsuario = tblmostrarUsu.getValueAt(fila, 0).toString();
        boolean activo = "ACTIVO".equals(tblmostrarUsu.getValueAt(fila, 3).toString());

        Usuario us = usuDao.buscarPorNombre(nomUsuario);
        if (us == null) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar el usuario.");
            return;
        }

        Frame parent = (Frame) SwingUtilities.getWindowAncestor(this);
        PanelRegistroUsu p = new PanelRegistroUsu(parent, true);
        p.activarModificacion(us.getCodUsuario(), us.getNomUsuario(), us.getEmpleado());
        p.setLocationRelativeTo(this);
        p.setSize(376, 580);
        p.setVisible(true);
        actualizarTabla();
    }//GEN-LAST:event_btnmodificarActionPerformed

    private void btneliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarActionPerformed
        int fila = tblmostrarUsu.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla.");
            return;
        }
        String nomUsuario = tblmostrarUsu.getValueAt(fila, 0).toString();
        boolean activo = "ACTIVO".equals(tblmostrarUsu.getValueAt(fila, 3).toString());

        Usuario us = usuDao.buscarPorNombre(nomUsuario);
        if (us == null) {
            JOptionPane.showMessageDialog(this, "No se pudo cargar el usuario.");
            return;
        }
        if (us.getCodUsuario() == seccion.getUsuario().getCodUsuario()) {
            JOptionPane.showMessageDialog(this, "No puede desactivar su propio usuario.");
            return;
        }

        String accion = activo ? "desactivar" : "reactivar";
        int r = JOptionPane.showConfirmDialog(this,
                "¿Seguro que desea " + accion + " al usuario " + nomUsuario + "?",
                "Confirmar", JOptionPane.YES_NO_OPTION);
        if (r != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            usuDao.cambiarEstado(us.getCodUsuario(), !activo);
            actualizarTabla();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al cambiar el estado: " + e.getMessage());
        }
    }//GEN-LAST:event_btneliminarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnagregar;
    private javax.swing.JButton btnbuscar;
    private javax.swing.JButton btneliminar;
    private javax.swing.JButton btnmodificar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel11;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JPanel jPanel13;
    private javax.swing.JPanel jPanel14;
    private javax.swing.JPanel jPanel15;
    private javax.swing.JPanel jPanel16;
    private javax.swing.JPanel jPanel17;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTable tblmostrarUsu;
    // End of variables declaration//GEN-END:variables
}
