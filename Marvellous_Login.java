import javax.swing.*;
import java.awt.event.*;

class Marvellous_Login extends JFrame
{
    public Marvellous_Login(String title, int width, int height)
    {
        setTitle("Marvellous Login Form");
        setSize(width, height);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
public class Login_FormX
    {
        public static void main(String[] a)
        {
           Marvellous_Login m = new Marvellous_Login("PPA",400,300);
        }
    }
