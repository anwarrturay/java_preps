package oops;
class BankTransfer implements PaymentMethod{
    @Override
    public void pay(double amount) {
        System.out.println("Processing bank transfer payment. "+amount);
    }
}
