#include<iostream>
#include<conio.h>
using namespace std;
class Add
{
	public:
		int a,b;
	private:
		friend void Addition(Add ad)
		{
			int c;
			c=ad.a +ad.b;
			cout<<"Addition ="<<c;
		}
	public:
		void accept();
};
void Add::accept()
{
	cout<<"Enter two numbers =";
	cin>>a>>b;
}
int main()
{
	Add s;
	s.accept();
	Addition(s);
	return 0;
}
