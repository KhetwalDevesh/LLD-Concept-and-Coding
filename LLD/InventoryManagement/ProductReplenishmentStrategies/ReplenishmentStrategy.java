package InventoryManagement.ProductReplenishmentStrategies;

import InventoryManagement.ProductsFactory.Product;

public interface ReplenishmentStrategy {
    void replenish(Product product);
}
