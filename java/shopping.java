import java.util.*;
class shopping
{

public static void main(String args[]){
int n;
System.out.println("enter choice :");
Scanner s=new Scanner(System.in);
n=s.nextInt();
switch(n)
{
case 1:
System.out.println("shirt");
break;
case 2 :
System.out.println("food");
 break;
case 3:
System.out.println("school related");
break;
default :
System.out.println("invalid choice");
}
}
}