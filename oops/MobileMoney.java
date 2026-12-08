package oops;
class MobileMoney implements PaymentMethod {
    
    @Override 
    public void pay(double amount){
        System.out.println("Processing mobile money payment."+amount);
    }
}