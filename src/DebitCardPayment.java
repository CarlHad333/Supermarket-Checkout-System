public class DebitCardPayment extends BankCard {
    private String cvv;

    public DebitCardPayment(String cardNumber, String pin, String expiryDate, String cvv, Customer owner) {
        super(pin, expiryDate, owner);
        this.cardNumber = cardNumber;
        this.cvv = cvv;
    }

    @Override
    public boolean pay(double amount) {
        if (verifyPayment()) {
            System.out.println("Processing debit card payment for amount: " + amount);
            return true;
        }
        return false;
    }

    @Override
    public boolean verifyPayment() {
        return cardNumber != null && pin != null && verifyPin(pin) && cvv != null;
    }

    @Override
    public String getPaymentType() {
        return "Debit Card";
    }
} 