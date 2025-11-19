#include <stdio.h>
#include<conio.h>
struct hotel
{
  int floor;
  int room;
  char name[40];
 int month;
 int year;
};

void first(struct hotel log);
void second(struct hotel log);
void third(struct hotel log);
void fourth(struct hotel log);

void main()
{
  struct hotel log;
  first(log);
  getch();
}

void first(struct hotel log)
{//struct hotel log;
  int num;
 // clrscr();
  system("CLS");
   printf("*****************************************\n");
  printf("******************   VPASSS LODGING  *****************\n"); 
  printf("******************************************\n\n");
 
  printf(" enter 1 for add customer info\n");
  printf(" enter 2 for view information\n");
  printf(" enter 3 for edit information\n");
  printf(" enter 4 for delete information\n");
  printf(" enter 5 for exit\n");
  scanf("%d",&num);
  
  if(num==1)
  {
  second(log);
  }
  else if(num==2)
  {
  third(log);
  }
  else if(num==4)
  {
  fourth(log);
  }
  //else if(num==3)
 //fourth();
  //else if(num==4)
  //fifth();
  getch();
  }
  
 void second(struct hotel log)
  { 
    
    int g;
   // clrscr();
   system("CLS");
   printf("*******************************************\n");
  printf("*******************   VPASSS LODGING  ******************\n"); 
  printf("******************************************\n\n");
   
   printf(" enter floor number do you want\n ");
   scanf("%d",&log.floor);
   printf(" enter room number of floor\n ");
   scanf("%d",&log.room);
   printf(" enter your name\n ");
   scanf("%s",&log.name);
   printf(" enter month of your dob\n ");
   scanf("%d",&log.month);
   printf(" enter year of your dob\n ");
   scanf("%d",&log.year);
  
   printf("\n\n________________INPUT PROCESS FINISHED_________________\n\n");
   
   printf("\n\n enter 0 to go main menu : ");
   scanf("%d",&g);
   // first();
   if(g==0)
    {
     first(log);
    }
      getch();
    }
  
 void third(struct hotel log)
{ // clrscr();
//struct hotel log;
int g;
   system("CLS"); 
   printf("***********************************************************\n");
  printf("******************   VPASSS LODGING  *****************\n"); 
  printf("******************************************\n\n");
  
  printf("\n\n***************** YOU ENTERED ********************\n\n");
   
   printf("\n\tfloor number is :");
   printf("\t%d",log.floor);
   printf("\n\troom number is :");
   printf("\t%d",log.room);
   printf("\n\tname is :");
   printf("\t%s",log.name);
   printf("\n\tmonth of your dob is :");
   printf("\t%d",log.month);
   printf("\n\tyear of your dob is :");
   printf("\t%d\n",log.year);

   
   printf("\n enter 0 to go main menu ");
   scanf("%d",&g);
   // first();
   if(g==0)
    {
     first(log);
    }
   getch();
  }
  
  void fourth(struct hotel log)
  { int g;
  	system("CLS");
  	printf("****************************************************\n");
  printf("******************   VPASSS LODGING  *****************\n"); 
  printf("******************************************\n\n");
  
  	log.floor=0;
  	log.room=0;
  	//log.name='0';
  	log.month=0;
  	log.year=0;
  	
  	printf("\n\n****************** INFORMATION DELETED *****************");
  	
   
   printf("\n\n enter 0 to go main menu\n\n");
   scanf("%d",&g);
   if(g==0)
    {
     first(log);
    }
	  getch();
  	 }
