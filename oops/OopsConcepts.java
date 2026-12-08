package oops;
import java.util.Scanner;
public class OopsConcepts{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        House newHouse = new House("grey", 5, "lightgray");
        BankAccount newAccount = new BankAccount("Anwar O.B Turay", "+23274912538", "Sadat@331539");


        System.out.println("Our new house color is: "+newHouse.houseColor);
        System.out.println("The house cointains: "+newHouse.numberOfRooms + " rooms");
        System.out.println("My room colour is: "+newHouse.roomColor);
        System.out.println("\n");

        System.out.println("Thanks for creating this account with us: "+newAccount.accountHolder);
        System.out.println("\n");
        System.out.println("Do you wish to deposit: Y / N ");
        String userInput = scanner.nextLine().trim();
        if(userInput.equalsIgnoreCase("y")){
            System.out.println("Enter Amount to deposit: ");
            double intendedAmount = scanner.nextDouble();
            if(intendedAmount <= 0){
                System.out.println("Amount can't be less than 0.");
            }else if(intendedAmount > 0){
                newAccount.deposit(intendedAmount);
                System.out.println("Amount deposited successfully.");
                System.out.println("Your balance is: "+newAccount.getBalance());
            }

        }else if(userInput.equalsIgnoreCase("n")){
            System.out.println("Ok then thanks for banking with us.");
        }else{
            System.out.println("❌ Invalid character entered.");
        }

        scanner.close();
    }
}
