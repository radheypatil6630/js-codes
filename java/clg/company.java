package clg;
import java.util.*;
class Employee
{
int salary;
String name,address,jobTitle;
Employee()
{
    salary=0;
    name="";
    address="";
    jobTitle="";

}
}
class Manager extends Employee
{
    Scanner sc=new Scanner(System.in);

  void set()
    {
        System.out.println("Enter name ");
        name=sc.next();
        System.out.println("Enter name ");
        name=sc.next();
        System.out.println("Enter name ");
        name=sc.next();    
    }
}
public class company {
    public static void main(String args[])
    {

    }
    
}
