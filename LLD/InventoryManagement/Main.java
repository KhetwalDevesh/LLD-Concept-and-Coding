package InventoryManagement;

import InventoryManagement.ProductReplenishmentStrategies.ReplenishmentStrategy;
import InventoryManagement.ProductReplenishmentStrategies.ConcreteReplenishmentStrategies.BulkOrderStrategy;
import InventoryManagement.ProductReplenishmentStrategies.ConcreteReplenishmentStrategies.JustInTimeStrategy;
import InventoryManagement.ProductsFactory.Product;
import InventoryManagement.ProductsFactory.ProductFactory;
import InventoryManagement.ProductsFactory.ConcreteProducts.ElectronicsProduct;
import InventoryManagement.enums.ProductCategory;

public class Main {
    public static void main(String[] args) {
        ReplenishmentStrategy replenishmentStrategy = new JustInTimeStrategy();
        InventoryManager inventoryManager = InventoryManager.getInstance(replenishmentStrategy);

        Warehouse warehouse1 = new Warehouse("Warehouse 1", "East Delhi");
        Warehouse warehouse2 = new Warehouse("Warehouse 2", "West Delhi");
        inventoryManager.addWarehouse(warehouse1);
        inventoryManager.addWarehouse(warehouse2);

        ProductFactory productFactory = new ProductFactory();
        Product laptop = productFactory.createProduct(ProductCategory.ELECTRONICS, "SKU1", "Laptop", 1000.0, 50, 25);
        // laptop.setBrand("Apple");
        Product tShirt = productFactory.createProduct(
                ProductCategory.CLOTHING, "SKU456", "T-Shirt", 20.0, 200, 100);
        Product apple = productFactory.createProduct(
                ProductCategory.GROCERY, "SKU789", "Apple", 1.0, 100, 200);
        warehouse1.addProduct(laptop, 15);
        warehouse1.addProduct(tShirt, 20);
        warehouse2.addProduct(apple, 50);

        // Set replenishment strategy to Just-In-Time
        inventoryManager.setReplenishmentStrategy(new JustInTimeStrategy());

        // Perform inventory check and replenish if needed
        inventoryManager.performInventoryCheck();

        // Switch replenishment strategy to Bulk Order
        inventoryManager.setReplenishmentStrategy(new BulkOrderStrategy());

        // Replenish a specific product if needed
        inventoryManager.checkAndReplenish("SKU123");
    }
}
