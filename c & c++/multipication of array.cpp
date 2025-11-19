#include<iostream>
using namespace std;
main()
{
	int i,j,k;
	int arr1[2][2],arr2[2][2],mul[2][2];
	cout<<"enter values  for array 1:";
	for(i=0;i<2;i++)
	{
		for(j=0;j<2;j++)
		{
			cin>>arr1[i][j];
		}
		cout<<"\n";
	}
	cout<<"display arr1 :\n";
	 for(i=0;i<2;i++)
	 {
	 	for(j=0;j<2;j++)
	 	{
     		cout<<"\t"<<arr1[i][j];
		 }
	 cout<<"\n";
	 }
	 	cout<<"enter values for arr2 :";
	for(i=0;i<2;i++)
	{
		for(j=0;j<2;j++)
		{
			cin>>arr2[i][j];
		}
		cout<<"\n";
	}
	cout<<"display arr2 :\n";
	 for(i=0;i<2;i++)
	 {
	 	for(j=0;j<2;j++)
	 	{
     		cout<<"\t"<<arr2[i][j];
		 }
	 cout<<"\n";
	 }
	
	cout<<"display multipication of 2D array....\n";
	for(i=0;i<2;i++)
     {
     	for(j=0;j<2;j++)
     	{
     		mul[i][j]=0;
     		for(k=0;k<2;k++)
     	
		 {	mul[i][j]+=arr1[i][k]*arr2[k][j]; }
		 }
	 }
	 for(i=0;i<2;i++)
	 {
	 	for(j=0;j<2;j++)
	 	{
     		cout<<"\t"<<mul[i][j];
		 }
	 cout<<"\n";
	 }
}
