public class Consumer implements Runnable {
    private Buffer buffer;

    public Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    @Override
    public void run() {
        try {
            while (true) { // Infinite loop to keep consuming
                buffer.consume();
                Thread.sleep(2000); // Pause for 2 seconds (slower than producer)
            }
        } catch (InterruptedException e) {
            System.out.println("Consumer was interrupted.");
        }
    }
}