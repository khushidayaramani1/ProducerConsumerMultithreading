public class Producer implements Runnable {
    private Buffer buffer;

    public Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            int value = 1;
            while (true) { // Infinite loop to keep producing
                buffer.produce(value++);
                Thread.sleep(1000); // Pause for 1 second
            }
        } catch (InterruptedException e) {
            // Exception handling is required whenever you use wait() or sleep()
            System.out.println("Producer was interrupted.");
        }
    }
}
