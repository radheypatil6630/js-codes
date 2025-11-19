#include<stdio.h>
main()
{
	int n,no,i,r,sum=0;
	public :


	
		for( i=1;i<=1000;i++)
		{
			n=i;
			sum=0;
		 while(n>0)
		  {
		  r=n%10;
		  sum=sum+(r*r*r);
		  n=n/10;
		  }
		  if(sum==i)
		  printf("%d\n",sum);
		 
		}
	}


