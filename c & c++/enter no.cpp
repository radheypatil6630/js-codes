#include<stdio.h>
main()
{
	int m,n,i,ans=1;
	printf("enter number for m: ");
	scanf("%d",&m);
	printf("enter numbef for m: ");
	scanf("%d",&n);
	for(i=1; i<n; i++)
	{
		ans=ans*m;
    }
    printf("ans=%d", ans);
}
