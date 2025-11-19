#include<iostream>
using namespace std;
void prime();
main()
{
	prime();	
}
void prime()
{
	int n,i,j,count=0;
	cout<<"enter no :";
	cin>>n;
	for(i=2;i<=n;i++)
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
	}
	if(count==0)
	cout<<"no is prime";
	else
	cout<<"no is not prime";
}
