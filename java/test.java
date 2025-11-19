//java
class  A extends  Thread
{
    public void run()
    {
         for(int i=1;i<=5;i++)
         {
             System.out.println("\t thread from A.i="+i);
         }
         System.out.println("Exit from a");
    }
}
class B extends Thread
{
    public void run()
    {
        for(int j=0;j<=5;j++)
        {
        System.out.println("\t thread from b.i="+j);
        }
        System.out.println("Exit from b");
    }
}
class C extends Thread{
     public void run()
     {
         for(int k=0;k<=5;k++)
         {
             System.out.println("\t Thread from c.i="+k);
         }
         System.out.println("exit from c");
     }
}
public class test
{
    public static void main(String args[])
    {
        new A().start();
        new B().start();
        new C().start();
        // A threadA=new A();
        // B threadB=new B();
        // C threadC=new C();

        // threadA.start();
        // threadB.start();
        // threadC.start();
    }
}