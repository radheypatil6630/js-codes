#include<iostream>
using namespace std;
void sum();
void sum(int ,int);
int sub();
int sub(int ,int);
main()
{
	int x,d,c,y,e,f;
	sum();
	sum(x,y);
    c=sub();
    cout<<"3rd sub :"<<c<<endl;
    d=sub(e,f);
    cout<<"4th substraction :"<<d<<endl;
}
void sum()
{
	int a,b;
	cout<<"enter no :";
	cin>>a>>b;
	cout<<"sum :"<<a+b<<endl;
}
void sum(int x,int y)
{
	cout<<"enter no for 2nd sum :";
	cin>>x>>y;
	cout<<"2nd sum :"<<x+y<<endl;
}
int sub()
{
	int p,q;
	cout<<"enter no :";
	cin>>p>>q;
	return p-q;
}
int sub(int e,int f)
{
	cout<<"enter no for 4th sum :";
	cin>>e>>f;
	return e-f;
}
