package InventoryManagement.observers;

import InventoryManagement.Warehouse;
import InventoryManagement.ProductReplenishmentStrategies.ReplenishmentStrategy;
import InventoryManagement.ProductsFactory.Product;

public class ReplenishmentObserver implements InventoryObserver {
    private ReplenishmentStrategy strategy;

    public ReplenishmentObserver(ReplenishmentStrategy strategy) {
        this.strategy = strategy;
    }

    public void setStrategy(ReplenishmentStrategy strategy) {
        this.strategy = strategy;
    }

    @Override
    public void onLowStock(Product product, Warehouse warehouse) {
        strategy.replenish(product);
    }
}
