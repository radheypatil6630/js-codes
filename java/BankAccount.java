import java.util.*;

public class BankAccount{

    double d_amount,w_amount,current_balance=0.0;
    Scanner sc=new Scanner(System.in);

   
    void deposit(){
        System.out.println("Enter amount for deposit :");
         d_amount=sc.nextDouble();

         current_balance+=d_amount;
        System.out.println("amount has successfully deposited !!!"+"\n total account balance is - "+current_balance);
        
    }

    void withdraw(){
        System.out.println("Enter amount for withdraw:");
        w_amount=sc.nextDouble();
        
        if(d_amount<w_amount){
                System.out.println("insuffient balance !!!");
        }else{
            current_balance-=w_amount;
            System.out.println("amount has successfully withdraw !!!"+"\n total account balance is - "+current_balance);
        }

    }
}
class SavingsAccount extends BankAccount{
void withdraw(){
    System.out.println("Enter amount for withdraw:");
    w_amount=sc.nextDouble();
    
    if(d_amount<w_amount){
            System.out.println("insuffient balance !!!");
    }else{
        if(current_balance-w_amount<=100)
        {
            System.out.println("minimize the withdraw amount because account balance cant below 100");
        }else{
            current_balance-=w_amount;
        System.out.println("amount has successfully withdraw !!!"+"\n total account balance is - "+(current_balance-w_amount));
        }
    }
}
public static void main(String[] args) {
    SavingsAccount ob=new SavingsAccount();
    ob.deposit();
    ob.withdraw();

}
}