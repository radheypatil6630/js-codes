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
class mul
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
class div:public add,public mul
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
	div d;
	d.show();
	d.display();
	d.show2();
	d.display2();
	d.show3();
	d.display3();
}
