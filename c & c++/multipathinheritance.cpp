#include<iostream>
using namespace std;
class a
{
	public :
		void display1()
		{
			cout<<" display a :\n";
		}
};
class b:virtual public a
{
	public :
		void display2()
		{
			cout<<"display b:\n";
		}
};
class c:virtual public a
{
	public:
	
	void display3()
	{
		cout<<"display  c :\n";
	}
};
class d:public b,public c
{
	public:
	void display4()
	{
		cout<<"display d :\n";
	}
};
main()
{
	d obj;
	obj.display1();
	obj.display2();
	obj.display3();
	obj.display4();
}
