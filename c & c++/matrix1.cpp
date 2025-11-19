#include<iostream>
#include<conio.h>
main()
{
	int arr[3][3],i,j;
	cout<<"enter even numbers :";
	for(i=0;i<3;i++)
	{
		for(j=0;j<3;j++)
		{
			cin>>arr[i][j];
		}
	}
	cout<<"display array of 3by3 matrix :\n";
	for(i=0;i<3;i++)
	{
		for(j=0;j<3;j++)
		{
			cout<<" "<<arr[i][j];
		}
		cout<<"\n";
	}
}
