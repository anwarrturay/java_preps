class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Runnable task is running");
    }
}

public class Main {
    public static void main(String[] args) {
        // creating the task to give the thread.
        PaymentTask paymenttask = new PaymentTask();
        EmailTask emailtask = new EmailTask();
        // giving the thread the task for execute.
        
        
        Thread paymenThread = new Thread(paymenttask);
        paymenThread.start();
        
        Thread emailThread = new Thread(emailtask);
        emailThread.start();
        
        // Because they've independent execution paths so you can't tell amongst which will execute


        // Demo motorollaDemo = new Demo();
        // Demo.name = "Posrche";
        // motorollaDemo.brand = "Motorolla";
        // motorollaDemo.price = 2567.98;

        // motorollaDemo.show();
        // Demo.show1(motorollaDemo);

        
    }
}

// Task task = new Task();
// Thread thread = new Thread(task);
// thread.start();