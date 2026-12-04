
class FoodItem {
    int itemId;
    String itemName;
    double price;

    FoodItem(int itemId, String itemName, double price) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.price = price;
    }

    void displayItem() {
        System.out.println(itemId + ". " + itemName + " - Rs." + price);
    }
}

public class FoodOrderingSystem {
    public static void main(String[] args) {

        FoodItem[] menu = {
            new FoodItem(1, "Pizza", 250),
            new FoodItem(2, "Burger", 120),
            new FoodItem(3, "Sandwich", 100),
            new FoodItem(4, "Pasta", 180)
        };

        int[] quantities = {2, 1, 3, 1};
        double total = 0;

        System.out.println("====== FOOD MENU ======");

        for (FoodItem item : menu) {
            item.displayItem();
        }

        System.out.println("\n====== ORDER DETAILS ======");

        for (int i = 0; i < menu.length; i++) {
            double amount = menu[i].price * quantities[i];
            total += amount;

            System.out.println(menu[i].itemName +
                " x " + quantities[i] + " = Rs." + amount);
        }

        System.out.println("------------------------");
        System.out.println("Total Bill: Rs." + total);

        if (total >= 500) {
            System.out.println("Discount: 10%");
            total = total - (total * 0.10);
        } else {
            System.out.println("Discount: Not applicable");
        }

        System.out.println("Final Amount: Rs." + total);
        System.out.println("Thank you for ordering!");
    }
}
