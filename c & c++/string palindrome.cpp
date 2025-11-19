#include<iostream>
#include<string.h>
using namespace std;
main()
{
	string m[20],n[20];
	cout<<"enter string :";
	cin>>n[10];
	strcpy(m,n);
	strrev(n);
	cout<<"reverse string :"<<n;
	if(strcmp(m,n)==0)
	cout<<"string is palondrome ";
	else
	cout<<"string is not palindrome ";
}
