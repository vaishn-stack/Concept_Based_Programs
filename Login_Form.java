import javax.swing.*;
import java.awt.event.*;

public class Login_Form extends JFrame
{
    public Login_Form()
    {
        setTitle("Marvellous Login Form");
        setSize(400,300);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] a)
    {
        new Login_Form();
    }
}