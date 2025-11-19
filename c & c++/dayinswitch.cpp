#include<iostream>
using namespace std;
main()
{
	int number;
	cout<<"enter number :";
	cin>>number;
	switch(number)
	{
		case 1:
			cout<<"sunday";
			break;
		case 2:
			cout<<"monday";
			break;
		case 3:
			cout<<"tuesday";
			break;
		case 4:
			cout<<"wedneaday";
			break;
		case 5:
			cout<<"thursday";
			break;
		case 6:
			cout<<"friday";
		    break;
		case 7:
			cout<<"saturday";
			break;
		default:
			cout<<"invalid choice";
	}
}
