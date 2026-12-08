package oops;
public class BankAccount{
    private double accountBalance = 0.00;
    private String accountHolder;
    private String phoneNumber;
    private String password;

    BankAccount(String accountHolder, String phoneNumber, String password){
        this.accountHolder = accountHolder;
        this.phoneNumber = phoneNumber;
        this.password = password;
    }

    public void deposit(double amount){
        if(amount > 0){
            accountBalance += amount;
        }
    }

    public double withdraw(double amount){
        if(amount > 0 && amount <= accountBalance){
            accountBalance -= amount;
        }

        return accountBalance;
    }

    public double getBalance(){
        return accountBalance;
    }
}