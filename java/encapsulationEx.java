import java.util.Scanner;

public class encapsulationEx {

    Scanner sc = new Scanner(System.in);

    

    private double balance = sc.nextDouble();

    private String accountHolderName = sc.next();

    private String accountNumber = sc.next();

    public void setAccountHolderName(String accountHolderName) {
        this.accountHolderName = accountHolderName;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public void deposit(double depositAmount){
    
        if( depositAmount < 1000){
            System.out.println("1000 isa minimum deposit amount ");
        }else{
            System.out.println("amount succesfully deposited");
            balance+=depositAmount;
        }  
        
    }
    
    public void withdraw(){
        System.out.println("enter withdraw amount : ");
        int withdrawAmout = sc.nextInt();
        if( withdrawAmout < 100){
            System.out.println("enter amount greate than 100");
        } else if (withdrawAmout > (int) balance) {
            System.out.println("insufficient balance ");
        }else {
            balance -= withdrawAmout;
            System.out.println("amount withdraw has done");
        }
    }

    public  static void main(String args[]){

        encapsulationEx obj = new encapsulationEx();
        obj.setAccountHolderName("radhey");
        obj.getAccountHolderName();
        obj.deposit(1000);
        obj.withdraw();


    }    
}
