import java.util.Scanner;
class autheticationfailure extends Exception
{
 autheticationfailure()
 {
  System.out.println("invalid password");
 }
}
class test1
{
public static void main(Stirng args[])
 {
 try
  {
   String pass;
   Scanner s=new Scanner(System.in);
   System.out.println("enter your password");
   pass=next();
   if(pass.equals("abcd"))
    {
      System.out.println("login successfully");
    }
  else
    {
      throw new autheticationfailure();
    }
  }
catch(autheticationfailure e)
  {
System.out.println(e);
  }
 }
}