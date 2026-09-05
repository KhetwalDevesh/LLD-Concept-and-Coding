package InventoryManagement.ProductReplenishmentStrategies.ConcreteReplenishmentStrategies;

import InventoryManagement.ProductReplenishmentStrategies.ReplenishmentStrategy;
import InventoryManagement.ProductsFactory.Product;

public class BulkOrderStrategy implements ReplenishmentStrategy {
    @Override
    public void replenish(Product product) {
        int current = product.getQuantity();
        int threshold = product.getThreshold();
        int toOrder = threshold * 5; // bulk = 5*threshold

        int deficit = threshold - current;
        // below condition useful when toOrder is some fixed value less than the deficit
        if (toOrder < deficit) {
            toOrder = deficit;
        }
        if (toOrder <= 0) {
            return;
        }

        product.setQuantity(current + toOrder);
        System.out.println(
                "[BULK] Replenished " + product.getName() + " + " + toOrder + " -> qty=" + product.getQuantity());
    }
}
