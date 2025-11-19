#include<stdio.h>
struct employee
{
	int id;
	int salary;
	char name[20];
}s;
void display(struct employee);
main()
{
	display(s);
}
void display(struct employee s)
	
	{
	int i,arr[10],n;
	printf("enter number :");
	scanf("%d",&n);
	for(i=0;i<n;i++)
	{
		printf("enter id :");
		scanf("%d",&s.id);
		printf("enter salary :");
		scanf("%d",&s.salary);
		printf("enter name :");
		scanf("%s",&s.name);
	}
	for(i=0;i<n;i++)
	{
		printf("\n id=%d \n salary=%d \n name=%s",s.id,s.salary,s.name);
	}
   }
