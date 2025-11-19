#include<iostream>
using namespace std;
main()
{
	int a=10,b=20;
	int *x=&a;
	int *y=&b;
	cout<<"addition :"<<a+b<<endl;
	cout<<"addition :"<<*x+*y;
}
