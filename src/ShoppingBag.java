import java.util.HashMap;
import java.util.Map;

public class ShoppingBag<T extends PricedItem<Integer>>{
    private Map<T,Integer> shoppingBag;
    ShoppingBag(){
        this.shoppingBag = new HashMap<>();
    }
    public void addItem(T item){
        shoppingBag.compute(item, (k,v) -> v == null ? 1 : v + 1);
        /*more verbose version:
        if(shoppingBag.get(item) == null) {
            shoppingBag.put(item, 1);
        } else {
            //shoppingBag.compute(item, (k, count) -> count);
            Integer count = shoppingBag.get(item);
            shoppingBag.put(item, count);
        }*/
    }
    public int getTotalPrice() {
        int sum = 0;
        for(T key : shoppingBag.keySet()) {
            sum += key.getPrice() * shoppingBag.get(key);
        }
        return sum;
    }

    @Override
    public String toString() {
        String s = "";
        for(T item : shoppingBag.keySet()) {
            s += item;
        }
        return s;
    }
}
