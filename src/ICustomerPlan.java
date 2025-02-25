interface ICustomerPlan {
    double discount = 0;
    double deliverydiscount = 0;
    String name = "Customer Plan";
    double getDiscount();
    double getDeliveryDiscount();
}