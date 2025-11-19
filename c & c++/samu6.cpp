#include<iostream>
#include<conio.h>
using namespace std;
class Swap
{
	public:
		int a,b;
	private:
		friend int interchange(Swap s)
		{
			int c;
			c=s.a;
			s.a=s.b;
			s.b=c;
			cout<<"after swapping a="<<s.a;
			cout<<"\nafter swapping b="<<s.b;
		}
	public:
		void accept();
};
void Swap::accept()
{
   cout<<"Enter two numbers a,b=";
   cin>>a>>b;	
}
int main()
{
	Swap sw;
	sw.accept();
	interchange(sw);
	return 0;
}

