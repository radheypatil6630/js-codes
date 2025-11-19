import java.util.*;
class vector1
{
public static void main(String args[])
{
Vector<Integer>vec=new Vector<>();
vec.addElement(10);
vec.addElement(20);
vec.addElement(30);
vec.addElement(40);
vec.addElement(50);

System.out.println("vector size :"+vec.size());
vec.removeElement(20);

System.out.println("after removing size :"+vec.size());
 }
}