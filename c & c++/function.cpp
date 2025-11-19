#include<iostream>
using namespace std;
int add(int ,int ); 
main()
{ 
    int a,b,c;
	c=add(a,b);
	cout<<"addition :"<<c;
}
int add(int a,int b)
{
	cout<<"enter values :";
	cin>>a>>b;
    return a+b;
}
