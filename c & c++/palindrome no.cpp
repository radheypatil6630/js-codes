#include<iostream>
using namespace std;
main()
{
	int r,n,no,sum=0;
	cout<<"enter number :";
	cin>>n;
	no=n;
	while(n>0)
	{
		r=n%10;
		sum=(sum*10)+r;
		n=n/10;
	}
		cout<<"no :"<<sum<<"\n";		
	if(sum==no)
	{
		cout<<" no is palindrome ";
	}
	else
	{
		cout<<"no is not palindrome ";
	}
}
