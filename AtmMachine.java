import java.util.Scanner;

public class AtmMachine {
    
    public static void main(String[] args) {
        
        double balance = 100.00;  // Starting balance
        
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to Ebenezer-ATM!");
        
        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option (1-4): ");
            String choice = input.nextLine();
            
            if (choice.equals("1")) {
                System.out.println("Your current balance is: $" + balance);
            } else if (choice.equals("2")) {
                System.out.print("Enter amount to deposit: $");
                double amount = input.nextDouble();
                input.nextLine(); // clear buffer
                if (amount > 0) {
                    balance += amount;
                    System.out.println("$" + amount + " deposited successfully.");
                } else {
                    System.out.println("Invalid deposit amount.");
                }
            } else if (choice.equals("3")) {
                System.out.print("Enter amount to withdraw: $");
                double amount = input.nextDouble();
                input.nextLine(); // clear buffer
                if (amount <= balance && amount > 0) {
                    balance -= amount;
                    System.out.println("$" + amount + " withdrawn successfully.");
                } else {
                    System.out.println("Insufficient funds or invalid amount.");
                }
            } else if (choice.equals("4")) {
                System.out.println("Thank you for banking with us. Goodbye!");
                break;
            } else {
                System.out.println("Invalid option. Please choose between 1–4.");
            }
        }
        
        input.close();
        
    }
}