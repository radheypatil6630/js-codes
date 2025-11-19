public class swapNumber {
    public static void main(String[] args) {
        int a=200;
        int b=30;
        System.out.print("Orignal value : "+a+" "+b);

        a=a+b;//50
        b=a-b;//50-30
        a=a-b;
        System.out.print("\n swap value : "+a+" "+b);
    }
    
}
