
package atributes;

import java.util.List;

public class Producer extends Thread {
    private final String producerId;
    private final int productsToProduce;
    private final List<String> productTypes;
    private final SharedBuffer storage;
    private final Config config;

    public Producer(String producerId, int productsToProduce, List<String> productTypes, SharedBuffer storage,
            Config config) {
        super(producerId);
        this.producerId = producerId;
        this.productsToProduce = productsToProduce;
        this.productTypes = productTypes;
        this.storage = storage;
        this.config = config;
    }

    @Override
    public void run() {
        try {
            for (int i = 0; i < productsToProduce; i++) {

                int sleep = (int) (Math.random() * (config.getMaxProductionTimeMs() + 1));
                Thread.sleep(sleep);

                int index = (int) (Math.random() * productTypes.size());
                String type = productTypes.get(index);

                int productId = storage.nextId();
                Product p = new Product(productId, type, producerId);

                System.out.println("producido: " + p + " por " + producerId + " (tiempo=" + sleep + "ms)");

                storage.put(p);
            }
        } catch (InterruptedException e) {
            System.out.println("Productor " + producerId + " interrumpido.");
            Thread.currentThread().interrupt();
        }
    }
}
