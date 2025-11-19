#include<stdio.h>
main()
{
	int a,b,ch;
	printf("enter two numbers :");
	scanf("%d%d",&a,&b);
	printf("enter choice : 1 2 3 4");
	scanf("%d",&ch);
	switch(ch)
	{
		case 1:
			printf("addition :%d",a+b);
			break;
		case 2:
			printf("division :%f",a/b);
			break;
		case 3:
			printf("substraction :%d",a-b);
			break;
		case 4:
			printf("multiplication :%d",a*b);
			break;
		default:
			printf("invalid choice ");
	}
}

