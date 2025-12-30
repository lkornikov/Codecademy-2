import java.util.Scanner;

public class TakeOutSimulator {
    Customer customer;
    FoodMenu menu;
    Scanner input;

    public TakeOutSimulator(Customer customer, FoodMenu menu, Scanner input) {
        this.customer = customer;
        this.menu = menu;
        this.input = input;
    }

    private <T> T getResponse(String userInputPrompt, UserInputRetriever<T> userInputRetriever) {
        while(true){
            System.out.println(userInputPrompt);
            int i = input.nextInt();
            try {
                return userInputRetriever.produceOutput(i);
            } catch (IllegalArgumentException e) {
                System.out.println("Your input value was invalid. Try again.");
            }
        }
    }

    private boolean shouldSimulate() {
        String userPrompt = "Input 1 means proceed with simulation or 0 stop simulation";
        UserInputRetriever<Boolean> inputRetriever = new UserInputRetriever<Boolean>() {
            @Override
            public Boolean produceOutput(int selection) throws IllegalArgumentException {
                if (selection != 0 && selection != 1 ) throw new IllegalArgumentException("invalid input");
                if(customer.getMoney() >= menu.getLowestCostFood().getPrice() && selection == 1) {
                    return true;
                } else {
                    return false;
                }
            }
        };
        return getResponse(userPrompt, inputRetriever);
    }

    public Food getMenuSelection() {
        String prompt = "Today's menu options\n" + menu.toString() + "Choose a menu item:... ";
        //System.out.println("Today's menu options\n" + menu.toString() + "Choose a menu item:... ");
        //int i = input.nextInt();
        /* verbose anonymous class
        UserInputRetriever<Food> inputRetriever = new UserInputRetriever<Food>() {
            @Override
            public Food produceOutput(int selection) throws IllegalArgumentException {
                return menu.getFood(selection);
            }
        };*/
        //more concise version: UserInputRetriever<Food> inputRetriever = selection -> menu.getFood(selection);
        //return ((UserInputRetriever<Food>) selection -> menu.getFood(selection)).produceOutput(input.nextInt());
        UserInputRetriever<Food> inputRetriever = selection -> {
            Food f =menu.getFood(selection-1);
            if (f==null) throw new IllegalArgumentException("wrong menu item");
            return f;
        };
        //return inputRetriever.produceOutput(input.nextInt());
        return getResponse(prompt, inputRetriever);

    }

    public boolean isStillOrderingFood() {
        String userPrompt = "Enter 1 to CONTINUE shopping or 0 to CHECKOUT: 1\n";
        /*Create an implementation of UserInputRetreiver that returns true if selection is 1 and false if selection is 0.
          This method should throw an IllegalArgumentException if selection is not 0 or 1.*/

        UserInputRetriever<Boolean> askUser = selection -> {
            if (selection != 0 && selection != 1) throw new IllegalArgumentException("wrong input");
            return selection == 1;
        };
        return Boolean.TRUE.equals(getResponse(userPrompt, askUser));
    }

    public void checkoutCustomer(ShoppingBag<Food> shoppingBag) {
        System.out.println("Processing payment...");
        int money = customer.getMoney() - shoppingBag.getTotalPrice();
        System.out.println("Your remaining money: $" + money);
        customer.setMoney(money);
        System.out.println("Your purchases: " + shoppingBag);
        System.out.println("\nThank you and enjoy your food!");
    }

    public void takeOutPrompt() {
        ShoppingBag<Food> shoppingBag = new ShoppingBag<>();
        int customerMoneyLeft = customer.getMoney();
        while(true) {
            System.out.printf("You have %d left to spend.\n", customerMoneyLeft);
            Food item = getMenuSelection();
            customerMoneyLeft -= item.getPrice();
            shoppingBag.addItem(item);
            boolean answer = isStillOrderingFood();
            if (answer==false) {
                checkoutCustomer(shoppingBag);
                break;
            }
        }
    }

    public void startTakeOutSimulator() {
        System.out.printf("Hello, welcome to my restaurant!\nWelcome %s!\n", customer.getName());
        //loop until the customer wants to exit the simulation
        while(true) {
            boolean b = shouldSimulate();
            if(b==false) break;
            takeOutPrompt();
        }
    }
}
