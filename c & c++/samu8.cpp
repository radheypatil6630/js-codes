#include<iostream>
#include<conio.h>
using namespace std;
class Number
{
	public:
		int a,b;
	public:
		void accept();
		void operation();
};
inline void Number::accept()
{
	cout<<"Enter two numbers a and b=";
	cin>>a>>b;
}
inline void Number::operation()
{
   cout<<"Addition="<<a+b;
   cout<<"\nSuntraction="<<a-b;
   cout<<"\nMultiplication="<<a*b;
   cout<<"\nDivision="<<a/b;
}
int main()
{
	Number n;
	n.accept();
	n.operation();
	return 0;
}
