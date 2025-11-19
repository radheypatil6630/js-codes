#include<stdio.h>
int main()
{
	void calsum(int,int);
	int no1,no2;
	printf("enter no1");
	scanf("%d",&no1);
	printf("enter no2");
	scanf("%d",&no2);
	calsum(no1,no2);
	return 0;
}
void calsum(int no1,int no2)
{
	int sum=no1+no2;
	printf("\n sum : %d",sum);
}
