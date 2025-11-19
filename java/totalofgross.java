import java.util.*;
interface gross
{
int ta=2000,da=3000;
public void gross_sal();
}
interface employee
{
String name="sourabh";
int basic_sal=10000;
}
class salary implements gross,employee
{
 double hra=5000;
public void display_sal()
{
gross_sal();
}
public void gross_sal()
{
double gross_sal;
System.out.println("name of employee : "+name);
gross_sal=basic_sal+ta+da+hra;
System.out.println("gross salary"+gross_sal);
}
}
public class totalofgross
{
public static void main(String args[])
{
  salary s=new salary();
s.display_sal();
}
}