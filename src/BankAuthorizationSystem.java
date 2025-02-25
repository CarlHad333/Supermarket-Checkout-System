public class BankAuthorizationSystem {
    public boolean requestAuthorization(String cardNumber, double amount) {
        // Dans un vrai système, ceci communiquerait avec le système bancaire
        // Pour simuler, nous allons simplement vérifier si le montant est < 10000
        if (amount < 10000) {
            System.out.println("Transaction authorized by bank for amount: " + amount);
            return true;
        }
        System.out.println("Transaction declined by bank: amount too high");
        return false;
    }

    public boolean verifyCardValidity(String cardNumber) {
        // Simulation de vérification de la validité de la carte
        return cardNumber != null && cardNumber.length() == 16;
    }
} 