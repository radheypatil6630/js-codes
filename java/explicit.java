class explicit
{
public static void main(String args[])
{
 System.out.println("variable created: ");
byte b=10;
short s=123;
int i=1200;
long l=1233832;
float f=1234.56f;
double d=0.2389467;

System.out.println("after converting ");
byte b1=(byte)s;
short s1=(short)i;
int i1=(int)l;
long l1=(long)f;
float f1=(float)d;

System.out.println("byte b1:"+b1);
System.out.println("short s1:"+s1);
System.out.println("int i1:"+i1);
System.out.println("long l1:"+l1);
System.out.println("float f1:"+f1);
}
}