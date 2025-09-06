// Real Life Problem: Bank & Accounts
// A Bank manages multiple Accounts.
// An Account cannot exist without a Bank (tight coupling).
// Accounts belong to a specific Bank object.
// Each account has:
// accountNumber
// balance
// Bank has methods:

// createAccount(accountNumber, initialBalance) → creates a new Account (inner class object).
// showAccounts() → prints all accounts for that bank.
// ⚡ Why non-static inner class here?
// Because an Account always belongs to a specific Bank.
// You cannot have an account without being linked to a bank.
// So Account should be a non-static inner class inside Bank.

// 👉 Expected Output:
// Bank: SBI
// Accounts:
// Account Number: 101, Balance: 5000
// Account Number: 102, Balance: 10000

// Bank: HDFC
// Accounts:
// Account Number: 201, Balance: 8000

// This scenario is low-level design thinking:
// Outer class: Bank
// Inner class: Account (non-static, tied to Bank instance)
// Composition relationship: Bank has many Accounts

import java.util.*;

public class Program2 {

    public static void main(String[] args) {

        Bank bank1 = new Bank("HDFC");
        bank1.createAccount(1234, 500);
         bank1.createAccount(6666, 1500);
        bank1.showAccounts();
      
    }
}

class Bank{

    private String name;
   private List<Account> accounts= new ArrayList<>();


   Bank(String name){
this.name= name;
   }

void createAccount(int accountNumber, double initialBalance){
Account account = new Account(accountNumber, initialBalance);
accounts.add(account);
}
   
void showAccounts(){
     System.out.println("Bank: "+ name);
        System.out.println("Accounts:");
        for (Account account : accounts) {
            System.out.println("Account Number: " + account.accountnumber + ", Balance: " + account.balance);
        }
}

class Account{

    private int accountnumber;
    private double balance;

private Account(int accountNumber, double initialBalance){

    this.accountnumber = accountNumber;
    this.balance= initialBalance;
}


}


}