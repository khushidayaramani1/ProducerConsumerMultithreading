import java.util.LinkedList;
import java.util.Queue;

public class Buffer {
    private Queue<Integer> queue = new LinkedList<>();
    private final int MAX_SIZE = 5;

    public synchronized void produce(int item) throws InterruptedException {
        while (queue.size() == MAX_SIZE) {
            System.out.println("Queue is full! Producer is waiting...");
            wait();
        }

        queue.add(item);
        System.out.println("Produced: " + item + " (Queue size: " + queue.size() + ")");
        notifyAll();
    }

    public synchronized int consume() throws InterruptedException {
        while (queue.isEmpty()) {
            System.out.println("Queue is empty! Consumer is waiting...");
            wait();
        }

        int item = queue.poll();
        System.out.println("Consumed: " + item + " (Queue size: " + queue.size() + ")");
        notifyAll();
        return item;
    }
}
