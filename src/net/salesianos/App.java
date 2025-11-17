import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import atributes.Config;
import atributes.Producer;
import atributes.Consumer;
import atributes.SharedBuffer;
import atributes.Product;

public class App {
    public static void main(String[] args) throws InterruptedException {

        int bufferCapacity = 5;
        int numProducers = 2;
        int numConsumers = 3;
        int productsPerProducer = 10;

        Config config = new Config(500, 800);

        List<String> productTypes = new ArrayList<>(Arrays.asList(
                "Tomate", "Lechuga", "Zanahoria", "Patata", "Cebolla",
                "Pepino", "Pimiento", "Ajo", "Berenjena", "Calabacín",
                "Espinaca", "Coliflor"));

        SharedBuffer storage = new SharedBuffer(bufferCapacity);

        List<Producer> producers = new ArrayList<>();
        for (int i = 1; i <= numProducers; i++) {
            String pid = "Productor-" + i;
            Producer p = new Producer(pid, productsPerProducer, productTypes, storage, config);
            producers.add(p);
        }

        int totalToProduce = numProducers * productsPerProducer;

        int baseConsume = totalToProduce / numConsumers;
        int remainder = totalToProduce % numConsumers;

        List<Consumer> consumers = new ArrayList<>();
        for (int i = 1; i <= numConsumers; i++) {
            int consumeCount = baseConsume + (i <= remainder ? 1 : 0);
            String cid = "Cliente-" + i;
            Consumer c = new Consumer(cid, storage, consumeCount, config);
            consumers.add(c);
        }

        System.out.println("=== INICIO SIMULACIÓN PRODUCTOR-CONSUMIDOR ===");
        System.out.println(
                "Capacidad buffer=" + bufferCapacity +
                        ", productores=" + numProducers +
                        ", consumidores=" + numConsumers +
                        ", totalProductos=" + totalToProduce);

        for (Consumer c : consumers) {
            c.start();
        }
        for (Producer p : producers) {
            p.start();
        }

        for (Producer p : producers) {
            p.join();
        }
        for (Consumer c : consumers) {
            c.join();
        }

        System.out.println("=== FIN SIMULACIÓN ===");
        System.out.println("Total producidos = " + storage.getTotalProduced());
        System.out.println("Total consumidos = " + storage.getTotalConsumed());

        if (storage.getTotalProduced() == storage.getTotalConsumed()) {
            System.out.println("Comprobación OK: total producido == total consumido");
        } else {
            System.out.println("ERROR: Desajuste entre producidos y consumidos");
        }
    }
}
