
public class Main {
    public static void main(String[] args) {
        // Create the single shared buffer
        Buffer sharedBuffer = new Buffer();

        // Create the thread objects, passing in the shared buffer
        Thread producerThread = new Thread(new Producer(sharedBuffer));
        Thread consumerThread = new Thread(new Consumer(sharedBuffer));

        // Start the threads!
        System.out.println("Starting the simulation...");
        producerThread.start();
        consumerThread.start();
    }
}
