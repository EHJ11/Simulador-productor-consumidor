import atributes.Producer;
import atributes.Consumer;
import atributes.SharedBuffer;
import atributes.Config;
import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws InterruptedException {

        SharedBuffer storage = new SharedBuffer(5);
        Config config = new Config(500, 800); // tiempos normales

        List<String> productTypes = new ArrayList<>();
        productTypes.add("Tomate");

        Producer producer = new Producer("Productor-1", 5, productTypes, storage, config);
        Consumer consumer = new Consumer("Consumidor-1", storage, 5, config);

        producer.setPriority(Thread.MAX_PRIORITY);
        consumer.setPriority(Thread.NORM_PRIORITY);

        System.out.println(" INICIO DEL EXPERIMENTO TRES ");

        producer.start();
        consumer.start();

        producer.join();
        consumer.join();

        System.out.println(" FIN DEL EXPERIMENTO TRES ");
        System.out.println("Total producidos = " + storage.getTotalProduced());
        System.out.println("Total consumidos = " + storage.getTotalConsumed());
    }
}
