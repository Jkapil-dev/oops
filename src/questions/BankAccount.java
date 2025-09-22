//2	Create a BankAccount class that contains account number, holder name, and balance.
// Include deposit and withdraw methods with validation.
package questions;

public class BankAccount {
    int accountNo;
    String holderName;
    int balance;

    BankAccount(int accountNo, String holderName,int balance){
        this.accountNo=accountNo;
        this.holderName=holderName;
        this.balance=balance;
    }
    void depositAmount(int depositAmount){
        if (depositAmount > 0) {
            balance += depositAmount;
            System.out.println("Money deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount.");
        }
        displayBalance();
    }
    void withdrawAmount(int withdrawAmount){
        if (withdrawAmount > balance) {
            System.out.println("Insufficient balance! Withdrawal denied.");
        } else if (withdrawAmount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= withdrawAmount;
            System.out.println("Money withdrawn successfully.");
        }
        displayBalance();
    }
    void displayBalance(){
        System.out.println("Your account balance:"+balance);
    }

    public static void main(String[] args){
        BankAccount NewAccount=new BankAccount(34213,"Babu bhaiya",10000);
        NewAccount.displayBalance();
        NewAccount.depositAmount(3000);
        NewAccount.withdrawAmount(2000);
    }
}
