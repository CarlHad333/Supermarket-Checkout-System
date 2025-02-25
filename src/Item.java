// Item class
class Item {
    private String name;
    private double price;
    private int quantity;
    private IItemCategoryDiscount category;
    private double weight;

    public Item(String name, double price, int quantity, IItemCategoryDiscount category, double weight) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.category = category;
        this.weight = weight;
    }

    public double getTotalPrice() {
        return category.applyCategoryDiscount(price) * quantity;
    }


    public double getWeight() {
        return weight;
    }

    public int getQuantity() {
        return quantity;
    }
}
