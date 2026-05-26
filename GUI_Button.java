import javax.swing.*;

public class GUI_Button
{
    public static void main(String[] a)
    {
        JFrame f = new JFrame("Marvellous PPA");
        f.setSize(400,300);

        JButton b = new JButton("OK");
        
        f.add(b);

        f.setLayout(null);

        f.setVisible(true);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // listener
    }
}