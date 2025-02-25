public class POS {
    private IPaymentStrategy paymentStrategy;
    private boolean transactionComplete;
    private BankAuthorizationSystem bankAuthSystem;

    public POS() {
        this.bankAuthSystem = new BankAuthorizationSystem();
    }

    public void setPaymentStrategy(IPaymentStrategy strategy) {
        this.paymentStrategy = strategy;
    }

    public boolean processPayment(double amount) {
        if (paymentStrategy == null) {
            System.out.println("No payment method selected");
            return false;
        }

        // Vérification de la carte et demande d'autorisation
        if (!verifyCardAndRequestAuthorization(amount)) {
            return false;
        }

        boolean paymentSuccess = paymentStrategy.pay(amount);
        if (paymentSuccess) {
            System.out.println("Payment successful using " + paymentStrategy.getPaymentType());
            transactionComplete = true;
        } else {
            System.out.println("Payment failed");
            transactionComplete = false;
        }
        return paymentSuccess;
    }

    private boolean verifyCardAndRequestAuthorization(double amount) {
        // Cette méthode simule le processus TAS
        System.out.println("Verifying card and requesting authorization...");
        
        // 1. Vérification de la carte
        if (!paymentStrategy.verifyPayment()) {
            System.out.println("Card verification failed");
            return false;
        }

        // 2. Demande d'autorisation à la banque
        return bankAuthSystem.requestAuthorization(
            ((BankCard)paymentStrategy).getCardNumber(),
            amount
        );
    }

    public void printReceipt() {
        if (transactionComplete) {
            System.out.println("Printing receipt...");
            // Add receipt printing logic here
        } else {
            System.out.println("No completed transaction to print receipt for");
        }
    }
} 