
class sprime
{
public static void main(String args[])
 {
 int i,j,n=16,flag=0;
for(i=2;i<=n;i++)
  {
  flag=0;
  for(j=2;j<i/2;j++)
   {
     if(i%j==0)
     {
     flag=1;
     break;
     }
   }
  }
if(flag==0)
    {
     System.out.println("no is prime");
     
    }
   else
    {
    System.out.println("no is not prime");
    }
 }
}