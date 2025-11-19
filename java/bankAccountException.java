import java.util.*;

class LowBalanceException extends Exception{
    LowBalanceException(){
        System.out.println("LowBalanceException caused!!!");
    }
}

class NegativeNumberException extends Exception{
    NegativeNumberException(){
        System.out.println("NegativeNumberException caused");
       
    }
}

public class bankAccountException {
Scanner sc=new Scanner(System.in);

   double current_balance=0.0,d_amount,w_amount;
     void deposit(){
        System.out.println("Enter amount for deposit :");
        d_amount=sc.nextDouble();

        current_balance+=d_amount;
       System.out.println("amount has successfully deposited !!!"+"\n total account balance is - "+current_balance);
       
     }
     void withdraw()throws LowBalanceException,NegativeNumberException{
        System.out.println("Enter amount for withdraw:");
        w_amount=sc.nextDouble();
        if(current_balance<0){
            throw new NegativeNumberException();
        }
        else{
        if(d_amount<w_amount){
                System.out.println("insuffient balance !!!");
        }else{
            if(current_balance-w_amount<=100) 
            {
                throw new LowBalanceException();
                // System.out.println("minimize the withdraw amount because account balance cant below 100");
            }else{
                current_balance-=w_amount;
            System.out.println("amount has successfully withdraw !!!"+"\n total account balance is - "+(current_balance-w_amount));
            }
        }
      }
    }
    
    public static void main(String[] args) {
        bankAccountException ob=new bankAccountException();
        ob.deposit();;
        try{
        ob.withdraw();}
        catch(LowBalanceException | NegativeNumberException e1){}
    }
}