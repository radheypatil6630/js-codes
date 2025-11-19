#include<iostream>
#include<conio.h>
using namespace std;
class Distance
{
	public:
		int m1,m2;
	private:
		friend int meter(Distance d)
		{
			return (d.m1 + d.m2);
		}
	public:
		void accept();
};
void Distance::accept()
{
	cout<<"Enter meter m1=";
	cin>>m1;
	cout<<"Enter meter m2=";
	cin>>m2;
}
int main()
{
	 Distance di;
	di.accept();
	cout<<"Sum of meters="<<meter(di);
	return 0;
}
