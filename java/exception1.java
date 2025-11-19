import java.util.*;
class exception1
{
public static void main(String args[])
 {
Scanner s=new Scanner(System.in);
 int a=0,b=0,res;
try
{
a=s.nextInt();
b=s.nextInt();
res=a/b;
System.out.println("Divide by "+res);
}
catch(ArithmeticException e)
{
System.out.println("no not divide by zero ");
}
catch(ArrayIndexOutOfBoundsException e1)
{
System.out.println("insufficient argument");
}
finally
{
res=a+b;
System.out.println(res);
}
}
}