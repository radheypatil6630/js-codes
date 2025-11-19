public class wrapper1
{
public static void main(String args[])
 {
int b=55;
String bb="45";

Integer x=new Integer(b);
Integer y=new Integer(bb);

System.out.println("tostring(b) :"+Integer.toString(b));
System.out.println("toHexstring(b) :"+Integer.toHexString(b));
System.out.println("toOctalstring(b) :"+Integer.toOctalString(b));
System.out.println("toBinarystring(b) :"+Integer.toBinaryString(b));
 }
}