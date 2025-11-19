#include<iostream>
#include<conio.h>
using namespace std;
class student
{
	public:
		int roll_no;
		float per;
		char name[20];
	public:
		void accept()
		{
			cout<<"Enter roll number,name and percentage"<<endl;
			cin>>roll_no>>name>>per;
		}
		void display()
		{
			
			cout<<"Name="<<name<<endl;
			cout<<"Roll number="<<roll_no<<endl;
			cout<<"Percentage="<<per<<endl;
		    
		}
};
int main()
{
	student s1,s2;
	s1.accept();
	s2.accept();
	if(s1.per>s2.per)
	{
		cout<<"student having greater percentage="<<endl;
		s1.display();
	}
	else
	{
		cout<<"student having greater percentage="<<endl;
		s2.display();
	}
	return 0;
}
