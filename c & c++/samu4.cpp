#include<iostream>
#include<conio.h>
using namespace std;
class city
{
	public:
		char name[30];
		int population;
	public:
		void getdata()
		{
			cout<<"CITY NAME =";
			cin>>name;
			cout<<"\n POPULATION =";
			cin>>population;
		}
		void display()
		{
			cout<<"name="<<name<<endl;
			cout<<"population="<<population<<endl;
		}
};
int main()
{
	city c[3];
	int i;
	for(i=0;i<3;i++)
	   c[i].getdata();
	for(i=0;i<3;i++)
	   c[i].display();
	return 0;
}
