import java.util.*;
class person
{
Scanner s=new Scanner(System.in);
 String name;
 int age;
void accept()
{
 System.out.println("enter name:");
name=s.next();
System.out.println("enter age:");
age=s.nextInt();
}
void display()
{
System.out.println("name: "+name);
System.out.println("age: "+age);
}
}

public class employee1 extends person
{
int salary;
String post;
void get()
{
System.out.println("enter salary: ");
salary=s.nextInt();
System.out.println("enter post: ");
post=s.next();
}
void put()
{
System.out.println("salary: "+salary);
System.out.println("post: "+post);
}
public static void main(String args[])
{
 employee1 e=new employee1();
 e.accept();
 e.get();
System.out.println("\n...Details of employee...");
e.display();
e.put();
}
}