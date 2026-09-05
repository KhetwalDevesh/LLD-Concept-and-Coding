package InventoryManagement.observers;

import InventoryManagement.Warehouse;
import InventoryManagement.ProductsFactory.Product;

public interface InventoryObserver {
    void onLowStock(Product product, Warehouse warehouse);
}
