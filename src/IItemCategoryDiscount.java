// Interface for Item Category Pricing Policies
interface IItemCategoryDiscount {

    double discount = 1;
    String name = "Pricing Policy";

    double applyCategoryDiscount(double price);
}
