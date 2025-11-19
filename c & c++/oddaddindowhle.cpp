#include<iostream>
using namespace std;
main()
{
	int i=10,sum=0;
	do
	{
		if(i%2!=0)
		{
		sum=sum+i;
	    }
	i++;
    }while(i<=20 && i>=10);
	cout<<"addition :"<<sum;
}
