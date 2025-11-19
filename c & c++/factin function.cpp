#include<iostream>
using namespace std;
int fact(int);
main()
{
	int n,f=1;
	cout<<"enter no :";
	cin>>n;
	f=fact(n);
	cout<<"factorial :"<<f;
}
int fact(int n)
{
	if(n==1)
	return 1;
	else
	return n*fact(n-1);
}
