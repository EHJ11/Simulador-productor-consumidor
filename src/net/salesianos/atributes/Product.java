package atributes;

public class Product {

    private final int id;
    private final String type;
    private final String producer;

    public Product(int id, String type, String producer) {
        this.id = id;
        this.type = type;
        this.producer = producer;
    }

    @Override
    public String toString() {
        return "Producto{id=" + id + ", tipo=" + type + ", productor=" + producer + "}";
    }
}
