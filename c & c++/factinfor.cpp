#include<iostream>
using namespace std;
main()
{
	int n,fact=1;
	cout<<"enter number :";
	cin>>n;
	for(int i=1;i<=n;i++)
	{
		fact=fact*i;
	}
	cout<<"factorial :"<<fact;
}
