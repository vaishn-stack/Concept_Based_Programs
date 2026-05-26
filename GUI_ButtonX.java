import javax.swing.*;

public class GUI_ButtonX
{
    public static void main(String[] a)
    {
        JFrame f = new JFrame("Marvellous PPA");
        JButton b = new JButton("OK");

        b.setBounds(100,100,150,50);

        f.add(b);

        f.setSize(400,300);

        f.setLayout(null);

        f.setVisible(true);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // listener
    }
}