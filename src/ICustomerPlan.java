interface ICustomerPlan {
    double discount = 1;
    String name = "Customer Plan";
    double applyDiscount(double price);
}