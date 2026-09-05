package InventoryManagement.ProductReplenishmentStrategies.ConcreteReplenishmentStrategies;

import InventoryManagement.ProductReplenishmentStrategies.ReplenishmentStrategy;
import InventoryManagement.ProductsFactory.Product;

public class JustInTimeStrategy implements ReplenishmentStrategy {
    @Override
    public void replenish(Product product) {
        int current = product.getQuantity();
        int threshold = product.getThreshold();
        int toOrder = threshold - current;
        if (toOrder <= 0) {
            return; // already at/above threshold
        }
        product.setQuantity(current + toOrder);
        System.out.println(
                "[JIT] Replenished " + product.getName() + " + " + toOrder + " -> qty=" + product.getQuantity());
    }
}
