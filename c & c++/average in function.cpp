#include<iostream>
using namespace std;
void avg(int arr[],float size)
{
	int total=0;
	float av=0;
	int i;
	for(i=0;i<size;i++)
	{
		total=total+arr[i];
	}
	cout<<"total :"<<total<<endl;
	av=total/size;
	cout<<"average :"<<av;
}
main()
{
	int arr[]={1,2,3,4,5};
	avg(arr,5);
}
