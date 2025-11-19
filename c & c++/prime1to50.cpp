#include<iostream>
using namespace std;
main()
{
	int i,j,count =0,n=0;
	for(j=2;j<=50;j++)
	{
		count=0;
		for(i=2;i<=j/2;i++)
		{
			if(j%i==0)
			{
			count++;
			break;
			}
		}
		if(count==0)
		{
			cout<<"  "<<j;
            n++;
		}
	}
	cout<<"total number of prime number in 1 to 50";
}
