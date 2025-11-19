#include<stdio.h>
int main (){
	// printf() displays the string
	int ch;
	printf("\n monday  \n 2. tuesday \n 3. wednesday \n 4.thusday \n 5. friday \n 6. saturday \n. sunday");
	scanf("%d", &ch);
	switch(ch)
	{
		case 1:printf("monday");
				break;
		case 2:printf("tuesday");
		        break;
		case 3:printf("wenesday");
		        break;
		case 4:printf("thusday");
		        break;
		case 5:printf("friday");
		        break;
		case 6:printf("saturday") ;
		        break;
		case 7:printf("sunday");
		        break;
		default:printf("Invalid choice");
	}
	return 0;
}

