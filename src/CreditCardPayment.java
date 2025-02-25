public class CreditCardPayment extends BankCard {
    private String cvv;

    public CreditCardPayment(String cardNumber, String pin, String expiryDate, String cvv, Customer owner) {
        super(pin, expiryDate, owner);
        this.cvv = cvv;
        this.cardNumber = cardNumber;
    }

    @Override
    public boolean pay(double amount) {
        if (verifyPayment()) {
            System.out.println("Processing credit card payment for amount: " + amount);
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
        return "Credit Card";
    }
}