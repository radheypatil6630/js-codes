#include<stdio.h>
main()
	int amt;
	float dis = 0,net;
	printf("enter amt:");
	scanf("%d",&amt);
	if(amt>=1000)
	{
		dis=amt*0.10;
	}
	net=amt-dis;
