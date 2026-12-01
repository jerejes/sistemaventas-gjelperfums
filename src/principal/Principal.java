package principal;
import Vista.Login;
import com.formdev.flatlaf.themes.FlatMacDarkLaf;
import java.util.Scanner;
import javax.swing.JOptionPane;
import javax.swing.UIManager;
import org.mindrot.jbcrypt.BCrypt;

public class Principal {
    public static void main(String[] args) {
        try 
        {
        
            UIManager.setLookAndFeel(new FlatMacDarkLaf());
    }catch (Exception x)
        {
            JOptionPane.showMessageDialog(null,"ERROR ");
        }
        Login lg = new Login();
        lg.setTitle("LOGIN");
        lg.setResizable(false);
        lg.setSize(800,800);
        lg.setLocationRelativeTo(null);
        lg.setVisible(true);
        
     }
}
