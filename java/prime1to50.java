import java.util.*;
class prime1to50
{
public static void main(String args[])
 {
Scanner s=new Scanner(System.in);
int num,sum=0,i,j,count=0;
System.out.println("enter no");
  num=s.nextInt();
for(i=2;i<=num;i++)
 {
  count=0;
  for(j=2;j<i;j++)
   {
    if(i%j==0)
    {
     count++;
     break;
    }
   }
  if(count==0)
   {
   System.out.println(i);
   }
 }
 }
}
