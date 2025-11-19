#include<iostream>
using namespace std;
main()
{
	int i;
	for(i=1;i<=10;i++)
	{
		if(i==3)
		{
			continue;
		}
		cout<<"\n"<<i;
	}
}
