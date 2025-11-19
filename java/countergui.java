import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class countergui extends JFrame implements ActionListener {
    JLabel l1;
 JTextField t1;
 JButton b1,b2,b3;

 countergui()
 {
    setLayout(null);
    l1=new JLabel("counter");
    l1.setBounds(100,50,150, 50);   
     t1=new JTextField();
    t1.setBounds(270,50,150, 50);
    b1=new JButton("counter up");
    b1.setBounds(100,250,50, 50);
    b2=new JButton("counter down");
    b2.setBounds(170,250,50, 50);
    b3=new JButton("reset");
    b3.setBounds(100,320,50, 50);

    b1.addActionListener(this);
    b2.addActionListener(this);
    b3.addActionListener(this);

    add(l1);add(t1);
    add(b1);add(b2);
    add(b3);

    setSize(400,400);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

 }
 public void actionPerformed(ActionEvent e)
 {
    int num1=Integer.parseInt(t1.getText());
    if(b1==e.getSource())
    {
        num1+=1;
        t1.setText(Integer.toString(num1));
    }
    if(b2==e.getSource())
    {
        num1-=1;
        t1.setText(Integer.toString(num1));
    }
    if(b3==e.getSource())
    {
        t1.setText("");
      
    }
    if (t1.getText()=="") {
        num1=1;
       t1.setText(Integer.toString(num1));
        
    }
    repaint();
}

 public static void main(String[] args) {
    countergui ob=new countergui();
 }

}
