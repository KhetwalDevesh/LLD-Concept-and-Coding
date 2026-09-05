package InventoryManagement.observers;

import InventoryManagement.Warehouse;
import InventoryManagement.ProductsFactory.Product;

public class AlertObserver implements InventoryObserver {
    @Override
    public void onLowStock(Product product, Warehouse warehouse) {
        System.out.println("[ALERT] Low stock: " + product.getName() + " at " + warehouse.getName() + " qty = "
                + product.getQuantity());
    }
}
