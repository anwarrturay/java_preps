package collections;
// TASK 2
public class BankAccount {

    private double balance = 0;

    public void deposit(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException(
                "Deposit amount must be greater than zero."
            );
        }

        balance += amount;
    }

    public void withdraw(double amount){
        if(amount <= 0){
            throw new IllegalArgumentException("Withdraw amount must be greater than zero");
        }else if(amount > balance){
            throw new IllegalStateException("Withdraw amount is greater than the remaining balance");
        }

        balance -= amount;
    }

    public double getBalance(){
        return balance;
    }
}