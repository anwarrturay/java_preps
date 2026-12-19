public class ThreadsSample {
    public static void main(String[] args) {
        // System.out.println("Application started.");

        // Thread thread = new Thread(()-> {
        // System.out.println("Running in another thread.");
        // });

        // // thread.run();

        // // Starts a new thread. since the JVM always starts a main thread.
        // thread.start();

        // Thread workerUnit = new Thread(()-> {
        // System.out.println("Worker is running.");
        // });

        // workerUnit.start();

        // System.out.println("Main thread continues");

        Thread paymentThread = new Thread(() -> {
            System.out.println("Processing payment");
        });

        Thread emailThread = new Thread(() -> {
            System.out.println("Sending email");
        });

        System.out.println("BEFORE THREAD STARTED STATE: "+paymentThread.getState());

        paymentThread.start();

        System.out.println("AFTER THREAD STARTED STATE: "+paymentThread.getState());
        emailThread.start();
    }
}
