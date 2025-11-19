import java.util.*;

public class primeNo {
    public static void main(String[] args) {
       
            Scanner sc=new Scanner(System.in);
        
            System.out.print("Enter number :- ");
            int number=sc.nextInt();
                    int flag=1;
            for (int i = 2; i < number; i++){
               
               
                if(number%i==0){
                        flag=0;
                        break;
                    }
             
            }
            if(flag!=0){
                System.out.println(" prime no");
            }else{
                System.out.println("not prime no");
            }
            
        
        

    }
    
}
