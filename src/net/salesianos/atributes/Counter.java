package atributes;

public class Counter {
    private int value = 0;

    public synchronized int increment() {
        value++;
        return value;
    }
}
