import javax.swing.*;

public class GUI_Close
{
    public static void main(String[] a)
    {
        JFrame f = new JFrame("Marvellous PPA");

        f.setSize(400,300);

        f.setVisible(true);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
