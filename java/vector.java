import java.util.*;
class vector
{
 public static void main(String args[])
 {
  Vector<Integer> v=new Vector<>();
  v.addElement(5);
  v.addElement(15);
  v.addElement(25);
  v.addElement(35);
for(int i=0;i<=v.size();i++)
{
 System.out.println(v.elementAt(i));
}
System.out.println("after removing element :");
v.removeElementAt(3);

for(int i=0;i<=v.size();i++)
{
System.out.println(v.elementAt(i));
}
}
}
