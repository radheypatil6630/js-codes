import java.util.Scanner;

public class armstrong {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number :");
        int num=sc.nextInt();

        int armstrong_no=0;
        int remainder;

        int copy_number=num;

        while(num>0){ //123
            remainder=num%10;
            armstrong_no=armstrong_no+(remainder*remainder*remainder);
            num=num/10;
        }

        if (copy_number==armstrong_no) {
            System.out.println(copy_number+" is armstrong no becuase its sum of all (cube of digits) is "+armstrong_no);
        }else{
            System.out.println(copy_number+" is not armstrong no becuase its sum of all (cube of digits) is "+armstrong_no);
        }

    }
}
