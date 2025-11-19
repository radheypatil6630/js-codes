#include<iostream>
using namespace std;
class base
{
	public:
	void show()
	{
		cout<<"show base class :\n";
	}
	void display()
	{
		cout<<"display base class :\n";
	}
};
class derived:public base
{
	public:
	void show()
	{
		cout<<"show derived class :\n";
	}
	void display()
	{
		cout<<"display derived class :\n";
	}
};
main()
{
	base b,*bptr;
	derived d;
	bptr=&b;
	bptr->show();
	bptr->display();
	cout<<"\n derived class :\n";
    bptr=&d;
	d.show();
	d.display();
}
