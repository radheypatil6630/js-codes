import institute.department;
import java.util.*;
class staff
{
public static void main(String args[])
{
department d=new department();
Scanner s=new Scanner(System.in);
String n;
System.out.println("enter teacher name :");
n=s.next();
d.teacher(n);
}
}