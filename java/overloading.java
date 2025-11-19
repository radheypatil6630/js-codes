public class overloading
{
int id;
String name;
overloading()
 {
  System.out.println("this is parameterized  constructor");
 }
overloading(int i,String n)
 {
  id=i;
  name=n;
 }
public static void main(String args[])
{
 overloading s=new overloading();
 System.out.println("id :"+s.id+"\n name: "+s.name);

System.out.println("parameterized constructor :");
overloading stud=new overloading(71,"radhey");
System.out.println("id :"+stud.id+"\n name :"+stud.name);
 }
}