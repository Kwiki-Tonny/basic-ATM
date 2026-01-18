import java.util.Scanner;

public class ATMSimulator{
    //global variable for balance
    private static double balance = 1000000;
    //function to carry out the ATM function--Deposit--Withdraw--Checkbalance
    //withdraw function

    static void withdraw(double amount){
        if(amount>balance && amount>0){
            System.out.println("Insufficient funds.");
        }else{
            balance -= amount;
            System.out.println("Withdrawal successful. Your current balance is: " + balance);
        }
    }

    //function for deposit
    static void deposit(double amount){
        if(amount<=0){
            System.out.println("Invalid, PLEASE ENTER AN AMOUNT GREATER THAN 0.");
        }else{
            balance += amount;
            System.out.println("Deposit successful. Your current balance is: " + balance);
        }
    }

    //function to check balance
    static void checkBalance(){
        System.out.println("Your current balance is: " + balance);
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        int choice;

        do{
            System.out.println("\n=== ATM Menu ===");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            choice = scanner.nextInt();

            switch(choice){
                case 1:
                    checkBalance();
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount = scanner.nextDouble();
                    deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount = scanner.nextDouble();
                    withdraw(withdrawAmount);
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option.");
            }
        }while(choice != 4);

        scanner.close();
    }
}