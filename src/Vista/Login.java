package Vista;

import javax.swing.JOptionPane;
import modelo.Usuario;
import dao.UsuariDAO;
import Vista.formGeneral;
import java.sql.SQLException;
import modelo.seccion;
public class Login extends javax.swing.JFrame {
    public static final UsuariDAO  usudao= new UsuariDAO();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());

    public Login() {
        initComponents();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        panelRedondeado1 = new modelo.PanelRedondeado();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jPanel4 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        txtClave = new javax.swing.JPasswordField();
        jPanel5 = new javax.swing.JPanel();
        btningresar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 0, 102));
        jPanel1.setLayout(new java.awt.BorderLayout());

        panelRedondeado1.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado1.setPreferredSize(new java.awt.Dimension(350, 700));
        panelRedondeado1.setLayout(new java.awt.GridLayout(10, 0, 0, 10));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(0, 0, 0));
        jPanel2.setOpaque(false);
        jPanel2.setLayout(new java.awt.GridBagLayout());

        jLabel2.setFont(new java.awt.Font("Swis721 BlkCn BT", 0, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(0, 0, 0));
        jLabel2.setText("bienvenido");
        jPanel2.add(jLabel2, new java.awt.GridBagConstraints());

        panelRedondeado1.add(jPanel2);

        jPanel3.setOpaque(false);
        jPanel3.setLayout(new java.awt.BorderLayout());

        jLabel1.setForeground(new java.awt.Color(0, 0, 0));
        jLabel1.setText("Correo");
        jPanel3.add(jLabel1, java.awt.BorderLayout.PAGE_START);

        txtUsuario.setBackground(new java.awt.Color(255, 255, 255));
        txtUsuario.setForeground(new java.awt.Color(0, 0, 0));
        jPanel3.add(txtUsuario, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(jPanel3);

        jPanel4.setOpaque(false);
        jPanel4.setLayout(new java.awt.BorderLayout());

        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Contraseña");
        jPanel4.add(jLabel3, java.awt.BorderLayout.PAGE_START);
        jPanel4.add(txtClave, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(jPanel4);

        jPanel5.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        jPanel5.setLayout(new java.awt.BorderLayout());

        btningresar.setText("Ingresar");
        btningresar.addActionListener(this::btningresarActionPerformed);
        jPanel5.add(btningresar, java.awt.BorderLayout.CENTER);

        panelRedondeado1.add(jPanel5);

        jPanel1.add(panelRedondeado1, java.awt.BorderLayout.LINE_END);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btningresarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btningresarActionPerformed
        String usuario = txtUsuario.getText().trim();
        String clave = new String(txtClave.getPassword());

        if (usuario.isEmpty() || clave.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Complete usuario y contraseña");
            return;
        }
        try {
            
            Usuario us =usudao.validarusuario(usuario, clave);
            if (us == null) 
            {
                JOptionPane.showMessageDialog(this, "Usuario o contraseña incorrectos",
                        "Acceso denegado", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            seccion.iniciar(us);
            formGeneral form1 = new formGeneral(seccion.getUsuario());
            form1.setSize(1280, 1050);
            form1.setLocationRelativeTo(null);
            form1.setVisible(true);
            this.dispose();
        }
        catch (SQLException e) 
        {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo conectar con la base de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btningresarActionPerformed
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private modelo.PanelRedondeado panelRedondeado1;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
