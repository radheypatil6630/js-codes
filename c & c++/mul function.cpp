#include<iostream>
using namespace std;
int mul(int ,int);
main()
{ 
    int c,a,b;
    c=mul(a,b);
	cout<<"multiplication :"<<c;
}
int mul(int a,int b)
{
	
	cout<<"enter a,b :";
	cin>>a>>b;
	return a*b;
	
}           
