import java.util.*;

public abstract class shape{
    int dim1,dim2;
    abstract void area(int dim1,int dim2);
}


 class triangle extends shape{
    void area(int dim1,int dim2){
        double area=0.5*dim1*dim2;
        System.out.println("area of triangle :"+area);
    }
}
class rectangle extends shape{
    void area(int dim1,int dim2){
        int area=dim1*dim2;
        System.out.println("area of rectangle :"+area);
    }
    public static void main(String[] args) {
        System.out.println("enter dimenesions a,b :");
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        triangle ob=new triangle();
        ob.area(a,b);
        rectangle ob1=new rectangle();
        ob1.area(a,b);
    }
}