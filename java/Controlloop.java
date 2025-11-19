import java.applet.*;
import java.awt.*;
/* 
<applet code="Controlloop.java"width=200 height=200>
</applet>
*/
public class Controlloop extends Applet
{
 public void paint(Graphics g)
  {
   for(int i=1;i<=4;i++)
    {
     if(i%2==0)
      {
       g.fillOval(90,i*50+10,50,50);
       g.setColor(Color.black);
      }
    else
      {
       g.fillOval(90,i*50+10,50,50);
       g.setColor(Color.pink);
      }   
    }
  }
}