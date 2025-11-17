
package atributes;

import java.util.LinkedList;

public class SharedBuffer {

    private final int capacity;
    private final LinkedList<Product> buffer;

    private int nextId = 0;
    private int totalProduced = 0;
    private int totalConsumed = 0;

    public SharedBuffer(int capacity) {
        this.capacity = capacity;
        this.buffer = new LinkedList<>();
    }

    public synchronized int nextId() {
        return nextId++;
    }

    public synchronized void put(Product p) throws InterruptedException {
        while (buffer.size() == capacity) {
            wait();
        }

        buffer.add(p);
        totalProduced++;

        notifyAll();
    }

    public synchronized Product take(String consumerId) throws InterruptedException {
        while (buffer.isEmpty()) {
            wait();
        }

        Product p = buffer.getFirst();
        buffer.removeFirst();
        totalConsumed++;

        notifyAll();
        return p;
    }

    public synchronized int getTotalProduced() {
        return totalProduced;
    }

    public synchronized int getTotalConsumed() {
        return totalConsumed;
    }
}
