package ComputerNetwork;
import java.util.*;
class hammingcode {
    static int length;
    public void getData()
    {
        
    
        System.out.println("enter length for data bit :");
        Scanner sc=new Scanner(System.in);
        length=sc.nextInt();
        
        int[] data=new int[length];
        
        System.out.println("Enter data in 1/0 form :");
      for(int i=0;i<length;i++)
      {
        data[i]=sc.nextInt();
        }
    }
public static void main(String args[])
    {
  
        hammingcode h=new hammingcode();
        h.getData();
    int parityno=0;

  
    
int b=length+1+parityno;
    while(Math.pow(2, parityno)<=b)
    {
       parityno++;
       Math.pow(2, parityno);
       b=length+parityno+1;
        System.out.println(parityno);
    }

    int parity[]=new int[parityno];
int newdata[]=new int[parityno+length];
    for(int i=0;i<=(parityno+length);i++)
    {

        System.out.print(i);
    }

   
     }
}
