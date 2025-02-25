public interface IPaymentStrategy {
    boolean pay(double amount);
    boolean verifyPayment();
    String getPaymentType();
} 