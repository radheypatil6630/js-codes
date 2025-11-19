#include<stdio.h>
main()
{
	int age;
	printf("enter avg :");
	scanf("%d",&age);
	if(age>18)
	{
		printf("person eligible for vote");
	}
	else
	{
		printf("person not eligible");
	}
}
