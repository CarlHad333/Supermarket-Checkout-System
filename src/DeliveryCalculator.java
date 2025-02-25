public class DeliveryCalculator {
    private static final double BASE_DELIVERY_FEE = 15.0;
    private static final double WEIGHT_THRESHOLD = 10.0;
    private static final double DISTANCE_THRESHOLD = 30.0;
    private static final double EXTRA_WEIGHT_FEE_PERCENTAGE = 0.05;

    public static double calculateDeliveryFee(double totalWeight, double distance, Customer customer) {
        double baseFee = calculateBaseDeliveryFee(totalWeight, distance);
        double customerDiscount = customer.getDeliveryDiscount();
        return baseFee * (1 - customerDiscount);
    }

    private static double calculateBaseDeliveryFee(double totalWeight, double distance) {
        double baseFee = BASE_DELIVERY_FEE;

        if (distance > DISTANCE_THRESHOLD) {
            baseFee += (distance - DISTANCE_THRESHOLD) * 0.5;
        }

        if (totalWeight > WEIGHT_THRESHOLD) {
            baseFee += (totalWeight - WEIGHT_THRESHOLD) * EXTRA_WEIGHT_FEE_PERCENTAGE * baseFee;
        }
        return baseFee;
    }
}