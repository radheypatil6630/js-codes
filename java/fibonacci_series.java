public class fibonacci_series {

    public static void main(String[] args) {
        int range=10;
        int a=0,b=1;
        int c;
        System.out.print(a+" , "+b+" , ");
        for(int i=2;i<range;i++){
            c=a+b;//0 1 1 2 3 
            System.out.print(c+" , ");
            a=b;
            b=c;
        }


    }

    
}
