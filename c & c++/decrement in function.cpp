#include<iostream>
using namespace std;
void increment(int i)
{
	cout<<" "<<i;
	i--;
	if(i>=1)
	increment(i);
	
}
main()
{
	increment(10);
}
