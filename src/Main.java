import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Création de la banque
        Bank bank = new Bank();

        // Création du client et de son compte bancaire
        Customer customer = new Customer("John", "Doe", new PlatinumDiscount(), 10.0, 20.0);
        CustomerBankAccount account = new CustomerBankAccount( 1000.0);
        Customer customer2 = new Customer("Paul", "Doe", new PrimeDiscount(), 30.0, 30.0);
        CustomerBankAccount account2 = new CustomerBankAccount( 100.0);


        // Création et association des cartes au client
        CreditCardPayment creditCard = new CreditCardPayment(
            "1234567890123456",
            "1234",
            "12/25",
            "123",
            customer
        );
        DebitCardPayment debitCard = new DebitCardPayment(
            "9876543210987654",
            "5678",
            "11/24",
            "456",
            customer
        );
        CreditCardPayment creditCard2 = new CreditCardPayment(
                "6543210987654321",
                "4321",
                "12/26",
                "321",
                customer2
        );
        DebitCardPayment debitCard2 = new DebitCardPayment(
                "0123456789654321",
                "8765",
                "11/26",
                "654",
                customer2
        );

        // Ajout des cartes au compte
        account.addCard(creditCard);
        account.addCard(debitCard);
        customer.addCard(creditCard);
        customer.addCard(debitCard);
        account2.addCard(creditCard2);
        account2.addCard(debitCard2);
        customer2.addCard(creditCard2);
        customer2.addCard(debitCard2);

        // Association du compte client à la banque
        bank.addCustomerAccount(customer, account);
        bank.addCustomerAccount(customer2, account2);

        // Création du supermarché
        SupermarketController supermarketController = new SupermarketController("SuperStore", 0.0, 0.0);

        // Création des items
        ArrayList<Item> items = new ArrayList<>();
        items.add(new Item("Milk", 2.50, 2, new DairyProductsCategoryDiscount(), 1.0));
        items.add(new Item("Carrots", 1.50, 3, new FreshVegetablesCategoryDiscount(), 0.5));

        // Calcul de la distance
        double distance = customer.calculateDistanceToSupermarket(supermarketController);
        System.out.println("Distance to supermarket: " + distance + " km\n");

        System.out.println("=== Processing Order with Credit Card ===");
        try {
            double total = supermarketController.processOrder(items, customer, creditCard, bank);
            System.out.println("Order processed successfully. Total amount (with delivery): €" + total);
            System.out.println("Remaining balance: €" + account.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Order failed: " + e.getMessage());
        }

        // Création des items
        items = new ArrayList<>();
        items.add(new Item("Cereal", 2.50, 2, new NoItemDiscount(), 5.0));
        items.add(new Item("Avocado", 1.50, 3, new FreshVegetablesCategoryDiscount(), 1));

        // Calcul de la distance
        double distance2 = customer2.calculateDistanceToSupermarket(supermarketController);
        System.out.println("Distance to supermarket: " + distance2 + " km\n");

        System.out.println("=== Processing Order with Credit Card ===");
        try {
            double total = supermarketController.processOrder(items, customer2, creditCard2, bank);
            System.out.println("Order processed successfully. Total amount (with delivery): €" + total);
            System.out.println("Remaining balance: €" + account2.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Order failed: " + e.getMessage());
        }

        System.out.println("\n=== Processing Order with Debit Card (Amount too high) ===");
        // Ajout d'items coûteux pour tester la limite
        items.add(new Item("Expensive Item", 15000, 1, new NoItemDiscount(), 5.0));
        try {
            double total = supermarketController.processOrder(items, customer, debitCard, bank);
            System.out.println("Order processed successfully. Total amount (with delivery): €" + total);
            System.out.println("Remaining balance: €" + account.getBalance());
        } catch (RuntimeException e) {
            System.out.println("Order failed: " + e.getMessage());
        }
    }
} 