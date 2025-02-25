import java.util.Map;

public abstract class BankCard implements IPaymentStrategy {
    private static final String ID_PREFIX = "CARD";
    protected String cardNumber;
    protected String pin;
    protected String expiryDate;
    protected Customer owner;

    public BankCard(String pin, String expiryDate, Customer owner) {
        this.cardNumber = ID_PREFIX + IdGenerator.getNextId(ID_PREFIX);
        this.pin = pin;
        this.expiryDate = expiryDate;
        this.owner = owner;
    }

    public String getCardNumber() {
        return cardNumber;
    }

    public Customer getOwner() {
        return owner;
    }

    protected boolean verifyPin(String enteredPin) {
        return this.pin.equals(enteredPin);
    }

    // Méthodes abstraites de IPaymentStrategy à implémenter par les sous-classes
    public abstract boolean pay(double amount);
    public abstract boolean verifyPayment();
    public abstract String getPaymentType();
} 