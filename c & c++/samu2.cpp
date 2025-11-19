#include<iostream>
#include<conio.h>
using namespace std;
class staff
{
	char name[30];
	float b_sal;
	float da,hra,g_s;
  public:
  	void getdata()
  	{
  		cout<<"Enter name=";
  		cin>>name;
  		cout<<"Enter basic salary=";
  		cin>>b_sal;
	}
	void calculate()
	{
		
		da=(b_sal * 74.5)/100;
		hra=(b_sal *30)/100;
		g_s=b_sal + da + hra;
	}
	void display()
	{
		cout<<"Name="<<name<<endl;
		cout<<"Basic salary="<<b_sal<<endl;
		cout<<"DA="<<da<<endl;
		cout<<"HRA="<<hra<<endl;
		cout<<"GROSS SALARY="<<g_s;
	}
};
int main()
{
	staff s;
	s.getdata();
	s.calculate();
	s.display();
	return 0;
}
