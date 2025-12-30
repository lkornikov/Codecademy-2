public class Food implements PricedItem<Integer> {
    private String name;
    private String description;
    private int price;
    @Override
    public Integer getPrice() {
        return this.price;
    }

    @Override
    public void setPrice(Integer price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "Enjoy " + name + " : " + description + " Cost: " + price + "\n";
    }

    public Food(String name, String description, int price) {
        this.name = name;
        this.description = description;
        this.price = price;
    }
}
