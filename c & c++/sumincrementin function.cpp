#include<iostream>
using namespace std;
void increment(int i)
{
	if(i%2==0)
	{
		cout<<" "<<i;
	}
    i++;
    if(i<=100)
    {
    	increment(i);
	}
}
main()
{
	increment(1);
}
