#include<iostream>
using namespace std;
void increment(int i)
{
	int r,n,sum=0;
	cout<<"enter no: ";
	cin>>n;
	while(n>0)
	{
		sum=sum*10;
		r=n%10;
		sum=sum+r;
		n=n/10;
	}
	cout<<"reverse no :"<<sum;
}
main()
{
	increment(1);
}
