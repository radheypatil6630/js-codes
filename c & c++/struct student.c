
#include<stdio.h>
struct student
{
  int id;
  char name[20];
}s;
main()
{
	struct student s;
	int i,n;
	printf("enter number :");
	scanf("%d",&n);
	for(i=1;i<=n;i++)
	{
	printf("enter id :");
	scanf("%d",&s.id);
    printf("enter name :");
    scanf("%s",&s.name);
    }
    printf(" \n...student detail...\n");
    for(i=1;i<=n;i++)
    {
    printf("\n\t id=%d\n\t name=%s",s.id,s.name);
    }
}
