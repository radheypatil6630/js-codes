import java.awt.*;
import java.applet.*;
/*<applet code="s1"width=200 height=200>
</applet>*/

public class s1 extends Applet
{
//constructors :
Label l1=new Label();
Label l2=new Label("radhey");
Label l3=new Label("radhey",Label.RIGHT);
public void init()
{
add(l1);
add(l2);
add(l3);

//methods :
l1.setText("Patil");
String a=l2.getText();
System.out.println("String :"+a);
int b=l2.getAlignment();
System.out.println("Alignment :"+b);
}
}
