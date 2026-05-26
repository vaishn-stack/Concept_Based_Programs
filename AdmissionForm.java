import java.awt.event.*;
import javax.swing.*;

public class AdmissionForm extends JFrame implements ActionListener {

    JTextField nameField, dobField, contactField;
    JTextArea addressArea;
    JRadioButton male, female;
    JComboBox<String> courseBox;
    JButton submitBtn, resetBtn;

    public AdmissionForm() {
        setTitle("Admission Inquiry Form");
        setSize(400, 500);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Labels
        JLabel nameLabel = new JLabel("Name:");
        nameLabel.setBounds(30, 30, 100, 25);
        add(nameLabel);

        JLabel genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(30, 70, 100, 25);
        add(genderLabel);

        JLabel courseLabel = new JLabel("Course:");
        courseLabel.setBounds(30, 110, 100, 25);
        add(courseLabel);

        JLabel dobLabel = new JLabel("DOB:");
        dobLabel.setBounds(30, 150, 100, 25);
        add(dobLabel);

        JLabel contactLabel = new JLabel("Contact:");
        contactLabel.setBounds(30, 190, 100, 25);
        add(contactLabel);

        JLabel addressLabel = new JLabel("Address:");
        addressLabel.setBounds(30, 230, 100, 25);
        add(addressLabel);

        // Fields
        nameField = new JTextField();
        nameField.setBounds(150, 30, 150, 25);
        add(nameField);

        male = new JRadioButton("Male");
        female = new JRadioButton("Female");
        male.setBounds(150, 70, 70, 25);
        female.setBounds(220, 70, 80, 25);

        ButtonGroup bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        add(male);
        add(female);

        String courses[] = {"BCA", "MCA", "BSc", "MSc"};
        courseBox = new JComboBox<>(courses);
        courseBox.setBounds(150, 110, 150, 25);
        add(courseBox);

        dobField = new JTextField();
        dobField.setBounds(150, 150, 150, 25);
        add(dobField);

        contactField = new JTextField();
        contactField.setBounds(150, 190, 150, 25);
        add(contactField);

        addressArea = new JTextArea();
        addressArea.setBounds(150, 230, 150, 60);
        add(addressArea);

        // Buttons
        submitBtn = new JButton("Submit");
        submitBtn.setBounds(80, 320, 100, 30);
        submitBtn.addActionListener(this);
        add(submitBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(200, 320, 100, 30);
        resetBtn.addActionListener(this);
        add(resetBtn);

        setVisible(true);
    }

    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == submitBtn) {
            String name = nameField.getText();
            String gender = male.isSelected() ? "Male" : "Female";
            String course = (String) courseBox.getSelectedItem();
            String dob = dobField.getText();
            String contact = contactField.getText();
            String address = addressArea.getText();

            JOptionPane.showMessageDialog(this,
                    "Form Submitted!\nName: " + name +
                    "\nGender: " + gender +
                    "\nCourse: " + course +
                    "\nDOB: " + dob +
                    "\nContact: " + contact +
                    "\nAddress: " + address);
        }

        if (e.getSource() == resetBtn) {
            nameField.setText("");
            dobField.setText("");
            contactField.setText("");
            addressArea.setText("");
            male.setSelected(false);
            female.setSelected(false);
            courseBox.setSelectedIndex(0);
        }
    }

    public static void main(String[] args) {
        new AdmissionForm();
    }
} 
