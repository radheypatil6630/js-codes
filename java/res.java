import java.util.*;
interface rectangle
{
	int i=20;
	int n=20;
	void call1();
}
interface circle
{
	double r=1;
	void call2();
}
class area implements rectangle,circle
{
	public void call1()
	{
	 System.out.println("area of rectangle is"+i*n);
	}
	public void call2()
	{
	 System.out.println("area of circle is"+3.14*r*r);
	}
}
public class res
{
	public static void main(String args[])
	{
	  area a=new area();
	  a.call1();
	  a.call2();
	}
}