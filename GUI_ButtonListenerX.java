import javax.swing.*;
import java.awt.event.*;

public class GUI_ButtonListenerX
{
    public static void main(String[] a)
    {
        JFrame f = new JFrame("Marvellous PPA");
        JButton b = new JButton("OK");

        b.setBounds(100,100,150,50);

        b.addActionListener(new ActionListener(){
            public void actionPerformed(ActionEvent aobj)          // callback function
            {
                JOptionPane.showMessageDialog(f,"Button Clicked...");
            }
        });

        f.add(b);

        f.setSize(400,300);

        f.setLayout(null);

        f.setVisible(true);

        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  // listener
    }
}