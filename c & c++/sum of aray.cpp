#include<iostream>
using namespace std;
main()
{
	int n,m,i,j;
	cout<<"enter row size :";
	cin>>n;
	cout<<"enter column size :";
	cin>>m;
	int arr1[n][m],arr2[n][m],sum[n][m];
	cout<<"enter values  for array 1:"<<n*m;
	for(i=0;i<n;i++)
	{
		for(j=0;j<m;j++)
		{
			cin>>arr1[i][j];
		}
		cout<<"\n";
	}
	
	cout<<"enter values for array 2 :";	
	for(i=0;i<n;i++)
	{
		for(j=0;j<m;j++)
		{
			cin>>arr2[i][j];
		}
		cout<<"\n";
	}
	
	cout<<"display sum of 2D array....\n";
	for(i=0;i<n;i++)
     {
     	for(j=0;j<m;j++)
     	{
     		sum[i][j]=arr1[i][j]+arr2[i][j];
     		cout<<"\t"<<sum[i][j];
		 }
		 cout<<"\n";
	 }
}
