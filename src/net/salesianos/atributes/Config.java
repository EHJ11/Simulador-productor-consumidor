package atributes;

public class Config {
    private final int maxProductionTimeMs;
    private final int maxConsumptionTimeMs;

    public Config(int maxProductionTimeMs, int maxConsumptionTimeMs) {
        this.maxProductionTimeMs = maxProductionTimeMs;
        this.maxConsumptionTimeMs = maxConsumptionTimeMs;
    }

    public int getMaxProductionTimeMs() {
        return maxProductionTimeMs;
    }

    public int getMaxConsumptionTimeMs() {
        return maxConsumptionTimeMs;
    }
}
