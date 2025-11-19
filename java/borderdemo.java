import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class borderdemo extends JFrame implements ActionListener {
    JLabel l1, l5;
    JTextField t1, t2;
    JButton b1, b2, b3;
    JPanel p1, p2;

    public borderdemo() {
        setLayout(new BorderLayout());

        // Panel for the input label and text field
        p1 = new JPanel();
        p1.setLayout(new BorderLayout());
        l1 = new JLabel("Enter number:");
        t1 = new JTextField(10);
        p1.add(l1, BorderLayout.NORTH);
        p1.add(t1, BorderLayout.SOUTH);

        // Panel for the buttons
        p2 = new JPanel();
        p2.setLayout(new GridLayout(1, 3));
        b1 = new JButton("Binary");
        b2 = new JButton("Octal");
        b3 = new JButton("Hex");
        p2.add(b1);
        p2.add(b2);
        p2.add(b3);

        // Panel for the result label and text field
        JPanel p3 = new JPanel();
        p3.setLayout(new BorderLayout());
        l5 = new JLabel("Result:");
        t2 = new JTextField(15);
        t2.setEditable(false);
        p3.add(l5, BorderLayout.NORTH);
        p3.add(t2, BorderLayout.SOUTH);

        // Adding panels to the frame
        add(p1, BorderLayout.NORTH);
        add(p2, BorderLayout.SOUTH);
        add(p3, BorderLayout.CENTER);

        b1.addActionListener(this);
        b2.addActionListener(this);
        b3.addActionListener(this);

        setSize(500, 400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        int num1 = Integer.parseInt(t1.getText());
        if (e.getSource() == b1) {
            t2.setText(Integer.toBinaryString(num1));
        } else if (e.getSource() == b2) {
            t2.setText(Integer.toOctalString(num1));
        } else if (e.getSource() == b3) {
            t2.setText(Integer.toHexString(num1));
        }
    }

    public static void main(String[] args) {
        new borderdemo();
    }
}
