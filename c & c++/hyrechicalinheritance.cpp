#include<iostream>
using namespace std;
class add
{
	int a,b;
	public :
		void show()
		{
			cout<<"enter no :";
			cin>>a>>b;
			
		}
		void display()
		{
		  cout<<"addition :"<<a+b<<endl;
		}
};
class mul:public add
{
	int a,b;
	public :
		void show2()
		{
			cout<<"enter no :";
			cin>>a>>b;
			
		}
		void display2()
		{
		  cout<<"multiplication :"<<a*b<<endl;
		}
};
class div:public add
{
	int a,b;
	public :
		void show3()
		{
			cout<<"enter no :";
			cin>>a>>b;
			
		}
		void display3()
		{
		  cout<<"division :"<<a/b;
		}
};
main()
{
	mul m;
	m.show();
	m.display();
	m.show2();
	m.display2();
	div d;
	d.show();
	d.display();
	d.show3();
	d.display3();
}
