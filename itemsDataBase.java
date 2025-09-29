package ReceiptVoucher;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

public class itemsDataBase extends Group14 {

    class InventoryItem {
        private String itemName;
        private int quantity;
        private float price;

        public InventoryItem(String itemName, int quantity, float price) {
            this.itemName = itemName;
            this.quantity = quantity;
            this.price = price;
        }

        // Getter methods
        public String getItemName() {
            return itemName;
        }

        public int getQuantity() {
            return quantity;
        }

        public BigDecimal getPrice() {
            return BigDecimal.valueOf(price);
        }

        // Setter methods (if needed)
        public void setQuantity(int quantity) {
            this.quantity = quantity;
        }

        public void setPrice(float price) {
            this.price = price;
        }
    }

    public class InventorySystem {
        // Make the inventory map a class-level variable
        private Map<String, InventoryItem> inventory = new HashMap<>();

        public InventorySystem() {
            // Initialize the inventory with some items
            inventory.put("Item1", new InventoryItem("Item1", 10, 5.99f));
            inventory.put("Item2", new InventoryItem("Item2", 5, 10.50f));
        }

        public void getItemsData() {
            // Display the current inventory
            System.out.println("Current Inventory:");
            for (InventoryItem item : inventory.values()) {
                System.out.println("Item: " + item.getItemName() +
                        ", Quantity: " + item.getQuantity() +
                        ", Price: $" + item.getPrice());
            }

            // Update quantity of an item
            if (inventory.containsKey("Item1")) {
                InventoryItem item1 = inventory.get("Item1");
                item1.setQuantity(item1.getQuantity() + 5);
            }

            // Display the updated inventory
            System.out.println("\nUpdated Inventory:");
            for (InventoryItem item : inventory.values()) {
                System.out.println("Item: " + item.getItemName() +
                        ", Quantity: " + item.getQuantity() +
                        ", Price: $" + item.getPrice());
            }
        }

        public BigDecimal getPrice(String itemName) {
            if (inventory.containsKey(itemName)) {
                return inventory.get(itemName).getPrice();
            } else {
                System.out.println("Item not found in inventory: " + itemName);
                return BigDecimal.ZERO; // Return zero if the item is not found
            }
        }

        // Method to update the price of an item
        public void updatePrice(String itemName, float newPrice) {
            if (inventory.containsKey(itemName)) {
                inventory.get(itemName).setPrice(newPrice);
                System.out.println("Price updated for " + itemName + " to $" + newPrice);
            } else {
                System.out.println("Item not found in inventory: " + itemName);
            }
        }
    }
}