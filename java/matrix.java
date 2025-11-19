import java.util.*;
class matrix{


  

    

    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        // int col,row;
        // System.out.println("Enter the number of columns: ");
        // col=sc.nextInt();
        // System.out.println("Enter the number of rows: ");
        // row=sc.nextInt();

        int a[][]=new int[2][2];
        
        int b[][]=new int[2][2];
        System.out.println("Enter 1st 2*2 matrix: ");
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter 2nd 2*2 matrix: ");
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
                b[i][j]=sc.nextInt();
            }
        }
       
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
                a[i][j]+=b[i][j];
            }
        }
        System.out.println("Addition of 2*2 matrix: ");
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
               System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println("Multiplication of 2*2 matrix: ");
        int c[][]=new int[2][2];
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
                 c[i][j]+=a[i][j]*b[j][i];
            }
        }
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
               System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("transpose of matrix: ");
        for (int i=0;i<2;i++){
            for(int j=0;j<2;j++)
            {
               System.out.print(a[j][i]+" ");
            }
            System.out.println();
        }

        //matrix ob=new matrix();
    }
}