#include<stdio.h>
main()
{
	int i,sum=0;
	do
	{
		if(i%2!=0)
		{
			sum=sum+1;
		}
		i++;
	}while(i<=30&&i>=-10);
	printf("sum=%d",sum);
}
