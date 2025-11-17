
package atributes;

public class Consumer extends Thread {
    private final String consumerId;
    private final SharedBuffer storage;
    private final int productsToConsume;
    private final Config config;

    public Consumer(String consumerId, SharedBuffer storage, int productsToConsume, Config config) {
        super(consumerId);
        this.consumerId = consumerId;
        this.storage = storage;
        this.productsToConsume = productsToConsume;
        this.config = config;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < productsToConsume; i++) {

                Product p = storage.take(consumerId);

                int sleep = (int) (Math.random() * (config.getMaxConsumptionTimeMs() + 1));

                System.out.println("CONSUMIENDO: " + p + " por " + consumerId + " (tiempo consumo=" + sleep + "ms)");

                Thread.sleep(sleep);

                System.out.println("CONSUMIDO: " + p + " por " + consumerId);
            }
        } catch (InterruptedException e) {
            System.out.println("Consumidor " + consumerId + " interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
