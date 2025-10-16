import java.util.Scanner;

class BankAccount {

    private String name;
    private double balance;

    public BankAccount(String name, double startingBalance) { //constructor
        this.name = name;
        this.balance = startingBalance;
    }


    public void deposit(double amount) { //deposit method
        balance = balance + amount;
    }


    public boolean withdraw(double amount) { //withdraw method
        if (amount > balance) { //cannot withdraw more money than what you have
            return false;
        }
        balance = balance - amount;
        return true;
    }

    public double getBalance() {
        return balance;
    }
}

public class Main {
    public static void main(String[] args) {
        double deposit;
        double withdrawAmount;

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter your name: ");
        String name = input.nextLine();

        double startingBalance = -1;
        while (startingBalance < 0) {
            try {
                System.out.print("Enter starting balance: "); //cannot be negative
                startingBalance = input.nextDouble();
                if (startingBalance < 0) {
                    throw new Exception("Starting balance cannot be negative.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
                input.nextLine(); //clear
                startingBalance = -1; //repeat the loop
            }
        }

        BankAccount myAccount = new BankAccount(name, startingBalance); //BankAccount object

        try {
            System.out.print("Enter deposit amount: ");
            deposit = input.nextDouble();

            if (deposit < 0) { //to keep the deposit above 0
                throw new Exception("Deposit cannot be negative.");
            }

            myAccount.deposit(deposit);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            System.out.print("Enter withdrawal amount: ");
            withdrawAmount = input.nextDouble();

            if (withdrawAmount < 0) {
                throw new Exception("Sorry, the withdrawal cannot be negative.");
            }

            boolean success = myAccount.withdraw(withdrawAmount); //cannot withdraw amount higher than balance
            if (!success) {
                System.out.println("Error: Not enough money in account.");
            }

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        System.out.println(name + ", here is your account balance." ); //print final message
        System.out.println("Final balance: $" + myAccount.getBalance());
        input.close();
    }
}