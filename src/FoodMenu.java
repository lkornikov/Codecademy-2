import java.util.ArrayList;
import java.util.List;

public class FoodMenu {
    private List<Food> menu;

    public FoodMenu() {
        menu = new ArrayList<>();
        menu.add(new Food("Beef", "fresh beef", 100));
        menu.add(new Food("Pork", "fresh pork", 120));
        menu.add(new Food("Vegetables", "fresh vegetables", 40));
    }

    @Override
    public String toString() {
        StringBuilder s = new StringBuilder();
        for (int i = 0; i < menu.size(); i++) {
            s.append((i + 1)).append(". ").append(menu.get(i));
        }
        return s.toString();
    }

    public Food getFood(int index) {
        try {
            return menu.get(index);
        } catch (IndexOutOfBoundsException e) {
            return null;
        }
    }

    public Food getLowestCostFood() {
        Food minPriceFood = null;
        int minPrice = 9999;
        for(Food f : menu) {
            if(f.getPrice() < minPrice) {
                minPriceFood = f;
                minPrice = f.getPrice();
            }
        }
        return minPriceFood;
    }
}
