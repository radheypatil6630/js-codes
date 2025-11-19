#include<stdio.h>
int main()
{
	void calsum(int rd);
	int rd;
	printf(" enter no1");
	scanf("%d",&rd);
	printf("enter no2");
	scanf("%d",&rd);
	calsum(rd);
	return 0;
}
void calsum(int rd)
{
	float area = 3.14*rd*rd;
	printf("\n sum : %d",area);
}
