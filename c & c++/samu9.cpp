#include<iostream>
#include<conio.h>
using namespace std;
class Number
{
	public:
		int c;
	public:
		Number()
		{
			c=10+20;
			cout<<"\nAddition="<<c;
		}
	
	~Number()
		{
			cout<<"\nEnd of program";
		}
};
int main()
{
	Number n;
	//n.accept();
//	n.display();
	return 0;
}
