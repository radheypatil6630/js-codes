import java.util.*;
class circle
{ 
// Scanner s=new Scanner(System.in);
float pi=3.14f;
int r;
//  void show()
//  {
//  System.out.println("enter radius :");
// //  r=s.nextInt();
//  }
void display(int r)
 {
 System.out.println("Radius :"+r);
 System.out.println("PI :"+pi);
 }
void area()
{
float a=pi*(r*r);
 System.out.println("area of circle :"+a);
}
}
class area
{

public static void main(String args[])
 {
 circle c=new circle();
//  c.show();
// Integer.parseInt(args[0]);
 c.r=Integer.parseInt(args[0]);
 c.display(c.r);
 c.area();
 }
}
