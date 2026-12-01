package Vista;
import javax.swing.JOptionPane;
import modelo.Usuario;
import dao.UsuariDAO;
import Vista.formGeneral;
import java.awt.Graphics;
import java.awt.Image;
import java.sql.SQLException;
import javax.swing.ImageIcon;
import javax.swing.JPanel;
import javax.swing.SpinnerNumberModel;
import modelo.seccion;
public final class Login extends javax.swing.JFrame {
    public static final UsuariDAO  usudao= new UsuariDAO();
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Login.class.getName());
    private Image imagen;
    public Login() {
        initComponents();
        lbluser.setIcon(icono("/imagenes/userlogin.png", 60));
        btningresar.setIcon(icono("/imagenes/logout.png", 20));
        

    }
    public javax.swing.ImageIcon icono(String ruta, int tam) {
        java.awt.Image img = new javax.swing.ImageIcon(getClass().getResource(ruta)).getImage();
        return new javax.swing.ImageIcon(img.getScaledInstance(tam, tam, java.awt.Image.SCALE_SMOOTH));
    }
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lblicono = new javax.swing.JLabel();
        panelRedondeado1 = new modelo.PanelRedondeado();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        lbluser = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        txtClave = new javax.swing.JPasswordField();
        btningresar = new javax.swing.JButton();
        lblfondo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());
        jPanel1.add(lblicono, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, -1, -1));

        panelRedondeado1.setBackground(new java.awt.Color(255, 255, 255));
        panelRedondeado1.setToolTipText("");
        panelRedondeado1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 17)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(23, 43, 58));
        jLabel1.setText("ACCEDE A TU CUENTA");
        panelRedondeado1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, -1, 20));

        jLabel2.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(23, 43, 58));
        jLabel2.setText("BIENVENIDO DE NUEVO");
        panelRedondeado1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 90, -1, -1));
        panelRedondeado1.add(lbluser, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 10, -1, -1));

        jLabel4.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 11)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(153, 153, 153));
        jLabel4.setText("Tus fragancias favoritas,pedidos y recomendaciones te esperan");
        panelRedondeado1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 150, 300, 50));

        jLabel5.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 12)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Contraseña");
        panelRedondeado1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 320, -1, -1));

        jLabel6.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 12)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(0, 0, 0));
        jLabel6.setText("Correo Electronico");
        panelRedondeado1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 210, -1, 20));

        txtUsuario.setBackground(new java.awt.Color(255, 255, 255));
        txtUsuario.setForeground(new java.awt.Color(0, 0, 0));
        txtUsuario.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        panelRedondeado1.add(txtUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 340, 50));

        txtClave.setBackground(new java.awt.Color(255, 255, 255));
        txtClave.setForeground(new java.awt.Color(0, 0, 0));
        txtClave.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        panelRedondeado1.add(txtClave, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 350, 340, 50));

        btningresar.setBackground(new java.awt.Color(23, 43, 58));
        btningresar.setFont(new java.awt.Font("Verdana Pro Cond Semibold", 0, 12)); // NOI18N
        btningresar.setForeground(new java.awt.Color(255, 255, 255));
        btningresar.setText("Entrar ami cuenta");
        btningresar.addActionListener(this::btningresarActionPerformed);
        panelRedondeado1.add(btningresar, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 450, 180, 70));

        jPanel1.add(panelRedondeado1, new org.netbeans.lib.awtextra.AbsoluteConstraints(220, 90, 380, 590));

        lblfondo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/fondoLogin.jpg"))); // NOI18N
        jPanel1.add(lblfondo, new org.netbeans.lib.awtextra.AbsoluteConstraints(-70, 0, 900, 800));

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

            Usuario us = usudao.validarusuario(usuario, clave);
            if (us == null) {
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
        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "No se pudo conectar con la base de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_btningresarActionPerformed
  
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btningresar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lblfondo;
    private javax.swing.JLabel lblicono;
    private javax.swing.JLabel lbluser;
    private modelo.PanelRedondeado panelRedondeado1;
    private javax.swing.JPasswordField txtClave;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
