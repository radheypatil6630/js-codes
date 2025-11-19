 package mathematical;
 import java.util.*;
 public class statics
 {
  
    //factorial,cube
    int fact=1;
    int cube=0;
    


    public void factorial(){
      Scanner sc=new Scanner(System.in);
      System.out.println("enter no :");
      int num=sc.nextInt();
    for(int i=1;i<=num;i++)
    {
         fact=fact*i;
        
    }
    System.out.println("factorial of "+num+" is :"+fact);
   }
   public void cube(){
      Scanner sc=new Scanner(System.in);
      System.out.println("enter no :");
      int num=sc.nextInt();
    cube=num*num*num;//3 1 =3
    System.out.println("cube of "+num+" is :"+cube);
   }
  
 }