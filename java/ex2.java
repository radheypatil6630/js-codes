import java.awt.*;
import java.applet.*;

/*<applet code="ex2" width=300 height=300>
</applet>*/
public class ex2 extends Applet
{
public void init()
{
Label l=new Label("Name");
l.setBackground(Color.pink);
Button b=new Button("Radhey");
b.setBackground(Color.orange);

add(l);
add(b);
}
}

