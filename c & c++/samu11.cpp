#include<iostream>
#include<conio.h>
#include<string.h>
using namespace std;
class Product
{
	int p_id;
	char name[30];
	float price;
  public:
  	Product()
  	{
  	   p_id=1;
       strcpy(name,"ice-cream");
	   price=200;	
	}
	Product(int pid,char pname[30],float p)
	{
		p_id=pid;
		strcpy(name,pname);
		price=p;
	}
	void display()
	{
		cout<<"\nName="<<name;
		cout<<"\nID="<<p_id;
		cout<<"\nPrice="<<price;
	}
};
int main()
{
	Product p1;
	Product p2(2,"cake",50);
	Product p3(3,"chocalate",100);
	p1.display();
	p2.display();
	p3.display();
	return 0;
}
