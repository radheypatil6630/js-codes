import java.util.*;

/**
 * sports
 */
public interface sports {
int smarks=0;
public void set();
    
}
public class result{
    Scanner sc=new Scanner(System.in);
    int rollno;
   public void setRollno(){
    System.out.println("enter student roll no: ");
     rollno=sc.nextInt();
   }

   public void getRollno(){
    System.out.println("rollNo is: "+rollNo);
   }
}
/**
 *  test extends student
 */
public class  test extends student {
Scanner sc=new Scanner(System.in);
int marks;
void setmarks(){
    System.out.println("enter marks: ");
    marks=sc.nextInt();
}
void getMarks(){
    System.out.println("marks of "+rollno+" is: "+marks);
}
    
}
class student extends test implements sports{
public static void main(String[] args) {
    result ob=new result();
    ob.setRollno();
    ob.setmarks();

    ob.getRollno();
    ob.getMarks();
    
}
}