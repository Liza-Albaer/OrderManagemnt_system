package products;

public class BulkProduct extends Product {
    private final int bulkThreshold;
    private final double discountPercent;

    public BulkProduct(String id, String name, double basePrice,
                       int bulkThreshold, double discountPercent) {
        super(id, name, basePrice);

        if (bulkThreshold < 2) {
            throw new IllegalArgumentException("Bulk threshold must be at least 2.");
        }
        if (discountPercent <= 0 || discountPercent > 50
                || Double.isNaN(discountPercent) || Double.isInfinite(discountPercent)) {
            throw new IllegalArgumentException("Discount must be greater than 0 and at most 50.");
        }

        this.bulkThreshold = bulkThreshold;
        this.discountPercent = discountPercent;
    }

    @Override
    public double calculateItemTotal(int quantity) {
        validateQuantity(quantity);

        double total = getBasePrice() * quantity;
        if (quantity >= bulkThreshold) {
            total -= total * discountPercent / 100.0;
        }
        return total;
    }

    @Override
    public String getPricingNote() {
        return String.format("%.0f%% off when buying %d or more",
                discountPercent, bulkThreshold);
    }
}
