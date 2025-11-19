class implicit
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
short s1=(short)b;
int i1=(int)s;
long l1=(long)i;
float f1=(float)l;
double d1=(double)f;

System.out.println("short s1:"+s1);
System.out.println("int i1:"+i1);
System.out.println("long l1:"+l1);
System.out.println("float f1:"+f1);
System.out.println("double d1:"+d1);
}
}