package oops;
class CreditCard implements PaymentMethod{
    @Override 
    public void pay(double amount){
        System.out.println("Processing credit card payment."+amount);
    }
}