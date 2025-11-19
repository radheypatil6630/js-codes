#include<iostream>
#include<conio.h>
using namespace std;
class Operations
{
  public:
	int x,y;
  public:
   Operations()
  	{
  	   cout<<"Enter two numbers";
	   cin>>x>>y;	
	}
	void display()
	{
		cout<<"Addition="<<x+y;
		cout<<"\nMultiplication="<<x*y;
		cout<<"\nSubtraction="<<x-y;
		cout<<"\nDivision="<<x/y;
	}
	~Operations()
  	{
  	   cout<<"\nEnd of program";
	   	
	}
};
int main()
{
	Operations o;
	o.display();
	return 0;
}
