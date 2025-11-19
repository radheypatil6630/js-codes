#include<iostream>
#include<conio.h>
using namespace std;
class employee
{ 
  public:
	int e_id;
	char e_name[30];
	float e_sal;
  public:
  	void getdata()
  	{
  		cout<<"\nEnter emp_id=";
  		cin>>e_id;
  		cout<<"\nEnter name=";
  		cin>>e_name;
  		cout<<"Enter salary=";
  		cin>>e_sal;
	}
	void display()
	{
		if(e_sal>25000)
		{
		  cout<<"Emp_id="<<e_id<<endl;
		  cout<<"Emp_name="<<e_name<<endl;
		  cout<<"Emp_sal="<<e_sal<<endl;
	    }
	}
	
};
int main()
{
	employee e[3];
	int i;
	for(i=0;i<3;i++)
	    e[i].getdata();
	for(i=0;i<3;i++)
        e[i].display();
   	return 0;
}
