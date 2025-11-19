#include<iostream>
using namespace std;
main()
{
	int n=13,i,j,count=0;
	for(i=2;i<=n;i++)
	{
		count=0;
		for(j=2;j<i/2;j++)
		{
			if(i%j==0)
			{
				count++;
				break;
			}
		}
	}
	if(count==0)
	cout<<"no is prime";
	else 
	cout<<"no is not prime";
}
