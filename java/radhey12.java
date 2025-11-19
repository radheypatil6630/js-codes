import javax.swing.*;
import java.awt.*;
import java.applet.*;

/*<applet code="radio3" width=300 height=300 >
</applet>*/

class radio3 extends JApplet
{
Container c=getContentPane();
ButtonGroup b=new ButtonGroup();
JRadioButton b1=new JRadioButton("male",new ImageIcon("radhey.JPG"),true);
JRadioButton b2=new JRadioButton("female",true);
public void init()
{
b.add(b1);
b.add(b2);
c.add(b);
}
}
