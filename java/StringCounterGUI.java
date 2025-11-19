import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class StringCounterGUI extends JFrame implements ActionListener {
    JLabel l1,l2;
    JTextField t1,t2;
    JTextArea t;
    JButton b1;

    public StringCounterGUI() {
        setLayout(null);
        
        l1 = new JLabel("Character count ");
        l1.setBounds(100, 50, 150, 50);   
        l2=new JLabel("word count ");
        l2.setBounds(100,120,150, 50);
                  
    t1=new JTextField();
    t1.setBounds(270,50,50, 50);
    t2=new JTextField();
    t2.setBounds(270,120,50, 50);
        t = new JTextArea();
        t.setBounds(150, 180, 150, 150);
        b1 = new JButton("Click");
        b1.setBounds(100, 350, 80, 50);

        b1.addActionListener(this);

        add(l1);add(t1);
        add(l2);add(t2);
        add(t);
        add(b1);

        setSize(500, 400);
        setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == b1) {
            String text = t.getText();
            int charCount = text.length();
            int wordCount = text.isEmpty() ? 0 : text.split("\\s+").length;

            t1.setText(Integer.toString( charCount));// it count space also
            t2.setText(Integer.toString(wordCount));
        }
    }

    public static void main(String[] args) {
        new StringCounterGUI();
    }
}
