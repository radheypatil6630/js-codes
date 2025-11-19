import java.awt.*;
import javax.swing.*;

public class RadioGui extends JFrame{
   JRadioButton b1,b2,b3;
   ButtonGroup b;

   RadioGui()
   {
    b=new ButtonGroup();
    b1=new JRadioButton("Red");
    b2=new JRadioButton("Green");
    b3=new JRadioButton("Blue");

    b.add(b1);b.add(b2);b.add(b3);

    add(b1);
    add(b2);
    add(b3);
    setLayout(new FlowLayout());
    setSize(300,300);
    setVisible(true);
   }

    public static void main(String args[]){
        RadioGui ob=new RadioGui();
    }
}