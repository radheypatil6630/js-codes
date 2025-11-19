import java.util.*;

/**
 * sports
 */
 interface sports {
int smarks=0;
public void set();
    
}
 class result{
    Scanner sc=new Scanner(System.in);
    int rollno;

    public void setRollno() {
        System.out.println("Enter student roll no: ");
        rollno = sc.nextInt();
    }

    public void getRollno() {
        System.out.println("Roll No is: " + rollno);
    }
}
/**
 *  test extends student
 */
 class  test extends result {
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
public class student extends test implements sports{
public void set(){
    System.out.println("interface called ");
}
    public static void main(String[] args) {
    student ob=new student();
    ob.setRollno();
    ob.setmarks();

    ob.getRollno();
    ob.getMarks();
    
}
}