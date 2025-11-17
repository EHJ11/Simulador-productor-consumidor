package atributes;

public class Product {

    private final String producerId;
    private final int productId;
    private final String type;
    private final long productionTimeMs;

    public Product(String producerId, int productId, String type, long productionTimeMs) {
        this.producerId = producerId;
        this.productId = productId;
        this.type = type;
        this.productionTimeMs = productionTimeMs;
    }

    public String getProducerId() {
        return producerId;
    }

    public int getProductId() {
        return productId;
    }

    public String getType() {
        return type;
    }

    public long getProductionTimeMs() {
        return productionTimeMs;
    }

    @Override
    public String toString() {
        return String.format("Product{id=%d, type=%s, from=%s, prodTime=%dms}",
                productId, type, producerId, productionTimeMs);
    }

}
