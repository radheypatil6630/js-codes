#include<iostream>
using namespace std;
class armstrong
{
	int n,no,r,sum=0;
	public :


	void display()
	{
		for(int i=1;i<=1000;i++)
		{
			n=i;
			sum=0;
		 while(n>0)
		  {
		  r=n%10;
		  sum=sum+(r*r*r);
		  n=n/10;
		  }
		  if(sum==i)
		  cout<<" "<<sum;
		 
		}
	}
};
main()
{
	armstrong a;

	a.display();
}
