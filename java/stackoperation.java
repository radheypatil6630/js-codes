import java.util.Scanner;

class stackoperation{
    int top=-1,max=3;
    int stack[]=new int[max];
    int element;
    Scanner sc=new Scanner(System.in);
    void push(){
        if(top>max)
        {
            System.out.println("stack is overflow");
        }
        else{
            System.out.println("enter new element: ");
            element=sc.nextInt();
            top++;
            stack[top]=element;
            System.out.println("element is pushed on to stack !!!");
        }
    }
    void pop(){
        if(top==-1){
            System.out.println("stack is in undeflow ");
        }else{
            element=stack[top];
            top--;
            System.out.println("element is poped onto stack !!!");
        }
    }
    void display(){
        if(top==-1){
            System.out.println("stack is empty");
        }else{
            System.out.println("Display stack : ");
          for(int i=0;i<=top;i++)
          {
            System.out.println(stack[i]+" ");
          }
            
          
        }
    }
    public static void main(String[] args) {
        stackoperation ob=new stackoperation();
        while(true){
        System.out.println("Enter your choice: \n 1.push \n 2.pop \n 3.display \n 4.exit");
        Scanner sc=new Scanner(System.in);
        int ch=sc.nextInt();
        switch (ch) {
            case 1:
                ob.push();
                break;
            case 2:
                ob.pop();
                break;
            case 3:
                ob.display();
                break;
            
            default:
                System.out.println("invalid choice !!!");
                break;
        }
    }
    }
}