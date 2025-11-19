#include<iostream>
using namespace std;
class space
{
	int a,b,c;
	public :
		void get(int x,int y,int z);
		void operator++();
		void display();
};
void space::get(int x,int y,int z)
{
	a=x;
	b=y;
	c=z;
}
void space::operator++()
{
	a=++a;
	b=++b;
	c=++c;
}
void space::display()
{
	cout<<a<<" "<<b<<" "<<c;
}
main()
{
	space s;
	s.get(10,20,30);
	cout<<"before execution :";
	s.display();
	++s;
	cout<<"\n after execution :";
	s.display();
}
