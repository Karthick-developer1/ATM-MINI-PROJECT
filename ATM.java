import java.util.*;
class ATM{
    public static void main(String[]args){
        int balance=10000;
        int pin=6235;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your pin:" );
        int enteredpin=sc.nextInt();
        if(enteredpin==pin){
            System.out.println("Access Granted.");
        
         while (true){
            System.out.println("ATM Menu:");
            System.out.println("1.Check Balance");
            System.out.println("2.Deposit");
            System.out.println("3.withdraw");
            System.out.println("4.Exit");
            System.out.println("choose an option: " );
            int choice=sc.nextInt();

            if(choice==1){
                System.out.println("your current balance is:" + balance);
            }
            else if(choice==2){
                System.out.println("Enter amount to deposit:");
                int deposit=sc.nextInt();
                if(deposit>0){
                    balance=balance+deposit;
                    System.out.println("Deposited successfully" );
                }
                else{
                    System.out.println("Invalid deposit amount." );
                }
            }
            else if(choice==3){
                System.out.println("Enter amount to withdraw:");
                int withdraw=sc.nextInt();
                if(withdraw>0 && withdraw<=balance){
                    balance=balance-withdraw;
                    System.out.println("please collect your money.");
                }
                else{
                    System.out.println("Insufficient balance or invalid amount.");
                }
            }
                else if(choice==4){
                    System.out.println("Thankyou for using the ATM. " );
                    break;
                }
        
                else {
                    System.out.println("invalid choice.Try again." );
                }
        }
        }
        
        else{
            System.out.println("Access Denied.Incorrect pin." );
        }
 }
}
    
