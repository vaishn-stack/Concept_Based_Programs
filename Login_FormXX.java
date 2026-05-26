import javax.swing.*;
import java.awt.event.*;

class Marvellous_Login //implements ActionListener
{
    public JFrame f;
    public JButton b;
    public JTextField t;
    public JPasswordField p;
    public JLabel UserLabel, PassLabel, ResultLabel;

    public Marvellous_Login(String title, int width, int height)
    {
       f = new JFrame();

       UserLabel = new JLabel("Username");

       UserLabel.setBounds(50,50,100,30);

       t = new JTextField();
       t.setBounds(150,50,150,30);

       PassLabel = new JLabel("Password");
       PassLabel.setBounds(50,100,100,30);

       p = new JPasswordField();
       p.setBounds(150,100,150,30);

       b = new JButton("Submit");
       b.setBounds(150,150,100,30);

       ResultLabel = new JLabel();
       ResultLabel.setBounds(150,200,250,30);

       f.add(b);
       f.add(t);
       f.add(p);
       f.add(UserLabel);
       f.add(PassLabel);
       f.add(ResultLabel);

       f.setTitle(title);
       f.setSize(width,height);
       f.setVisible(true);
    }
}

public class Login_FormXX
    {
        public static void main(String[] a)
        {
           Marvellous_Login m = new Marvellous_Login("Marvellous Login",400,300);
        }
    }
