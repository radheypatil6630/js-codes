import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

public class arithmeticgui extends JFrame implements ActionListener{
 JLabel l1,l2,l3;
 JTextField t1,t2,t3;
 JButton b1,b2,b3,b4,b5,b6;

 public arithmeticgui(){
    
    setLayout(null);
    l1=new JLabel("1st number ");
    l1.setBounds(100,50,150, 50);
    l2=new JLabel("2nd number ");
    l2.setBounds(100,120,150, 50);
    l3=new JLabel("Result ");
    l3.setBounds(100,200,150, 50);

    t1=new JTextField();
    t1.setBounds(270,50,150, 50);
    t2=new JTextField();
    t2.setBounds(270,120,150, 50);
    t3=new JTextField();
    t3.setBounds(270,200,150, 50);

    b1=new JButton("+");
    b1.setBounds(100,250,50, 50);
    b2=new JButton("-");
    b2.setBounds(170,250,50, 50);
    b3=new JButton("*");
    b3.setBounds(100,320,50, 50);
    b4=new JButton("/");
    b4.setBounds(170,320,50, 50);
    b5=new JButton("%");
    b5.setBounds(100,400,50, 50);
    b6=new JButton("clear");
    b6.setBounds(170,400,50, 50);

    b1.addActionListener(this);
    b2.addActionListener(this);
    b3.addActionListener(this);
    b4.addActionListener(this);
    b5.addActionListener(this);
    b6.addActionListener(this);

    add(l1);add(t1);
    add(l2);add(t2);
    add(l3);add(t3);
    add(b1);add(b2);
    add(b3);add(b4);
    add(b5);add(b6);

    setSize(400,400);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 }

 public void actionPerformed(ActionEvent e)
 {
    int num1=Integer.parseInt(t1.getText());
    int num2=Integer.parseInt(t2.getText());

    if(b1==e.getSource())
    {
        t3.setText(Integer.toString(num1+num2));
    }
    if(b2==e.getSource())
    {
        t3.setText(Integer.toString(num1-num2));
    }
    if(b3==e.getSource())
    {
        t3.setText(Integer.toString(num1*num2));
    }
    if(b4==e.getSource())
    {
        t3.setText(Integer.toString(num1/num2));
    }
    if(b5==e.getSource())
    {
        t3.setText(Integer.toString(num1%num2));
    }
    if(b6==e.getSource())
    {
        t1.setText("");
        t2.setText("");
        t3.setText("");
    }
 }
 public static void main(String[] args) {
    arithmeticgui ob=new arithmeticgui();
 }
}