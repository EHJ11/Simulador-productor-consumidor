import atributes.Producer;
import atributes.Consumer;
import atributes.SharedBuffer;
import atributes.Config;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws InterruptedException {

        SharedBuffer storage = new SharedBuffer(5);
        Config config = new Config(500, 800);

        List<String> productTypes = new ArrayList<>();
        productTypes.add("Tomate");

        Producer producer = new Producer("Productor-1", 5, productTypes, storage, config);
        Consumer consumer = new Consumer("Consumidor-1", storage, 5, config);

        System.out.println("=== INICIO EXPERIMENTO UNO ===");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println("=== FIN EXPERIMENTO UNO ===");
        System.out.println("Total producidos = " + storage.getTotalProduced());
        System.out.println("Total consumidos = " + storage.getTotalConsumed());
    }
}
