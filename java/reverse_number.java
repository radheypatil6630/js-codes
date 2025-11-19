public class reverse_number {
    public static void main(String args[]){
        int number=-1412;
        int remainder,reverse_number=0;

        int no=number;
        while(no!=0){
            remainder=no%10;
            reverse_number=(reverse_number*10)+remainder;
            no=no/10;
        }

        System.out.println("original number :-"+number +"\n reverse number :-"+reverse_number);

    }    
}
