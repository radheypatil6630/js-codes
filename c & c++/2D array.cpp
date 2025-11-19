#include<iostream>
using namespace std;
main()
{
	int n,m,i,j;
	cout<<"enter row size :";
	cin>>n;
	cout<<"enter column size :";
	cin>>m;
	int arr[n][m];
	cout<<"enter values :"<<n*m;
	for(i=0;i<n;i++)
	{
		for(j=0;j<m;j++)
		{
			cin>>arr[i][j];
		}
		cout<<"\n";
	}
	cout<<"display 2D array....\n";
	for(i=0;i<n;i++)
     {
     	for(j=0;j<m;j++)
     	{
     		cout<<"\t"<<arr[i][j];
		 }
		 cout<<"\n";
	 }
}
