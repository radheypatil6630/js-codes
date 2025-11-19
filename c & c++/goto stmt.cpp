#include<iostream>
using namespace std;

 main()
{
 int n;
 cout<<"enter no :";
 cin>>n;
 if(n%2==0)
 { goto even; }
 else
 { goto odd; }
 
 even :
 	{ cout<<"even no"; }
  goto end;
 odd :
 { cout<<"odd no"; }
 goto end;
 end :
 	return(0);
 	
}
