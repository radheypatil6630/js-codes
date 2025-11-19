import java.awt.*;
import javax.swing.*;
import java.awt.event.*;

class itemEvent extends JFrame implements ItemListener{
    JCheckBox c1,c2;
    JLabel l1;
itemEvent(){
    setLayout(null);
    c1=new JCheckBox("c");
    c1.setBounds(100,200,100,20);
    c2=new JCheckBox("c++");
    c2.setBounds(100,100,100,20);
    l1=new JLabel("state hhhhadf aeruweajfds");
    l1.setBounds(100,370,100,120);

   
    setSize(300,200);
    setVisible(true);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    add(c1);add(c2);add(l1);
    c1.addItemListener(this);
    c2.addItemListener(this);
}
public void itemStateChanged(ItemEvent e){
   if(e.getSource()==c1)
   {
    l1.setText("c select "+e.getStateChange());
   }else{
    l1.setText("c++ select "+e.getStateChange());
   }
}
public static void main(String[] args) {
    itemEvent ob=new itemEvent();
}
}