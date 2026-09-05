package VendingMachine2.entities;

import java.util.Map;

public class Inventory {
    Map<String, Item>items;
    Map<String, Integer>itemStock;

    public void addItem(Item item, Integer quantity){
        items.put(item.getCode(), item);
        itemStock.put(item.getCode(), quantity);
    }

    public Item getItem(String code){
        return items.get(code);
    }

    public void reduceStock(String code){
        itemStock.put(code, itemStock.get(code)-1);
    }

    public boolean isItemAvailable(String code){
        return itemStock.get(code) > 0;
    }
}
