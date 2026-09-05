package DesignPatterns.Structural.facade;

// Facade - single simplified interface
public class OrderFacade {
    private InventoryService inventory = new InventoryService();
    private PaymentService payment = new PaymentService();
    private WarehouseService warehouse = new WarehouseService();
    private DeliveryService delivery = new DeliveryService();
    private NotificationService notification = new NotificationService();

    // One simple method hides all complexity
    public void placeOrder(String item, double amount){
        System.out.println("=== Placing Order for: " + item + " ===");

        if(!inventory.check(item)){
            System.out.println("Out of stock!");
            return;
        }

        if(!payment.process(amount)){
            System.out.println("Payment failed!");
            return;
        }

        warehouse.pack(item);
        delivery.schedule(item);
        notification.send("Order placed for " + item);
        System.out.println("=== Order Complete! ===\n");
    }

    public void cancelOrder(String item){
        System.out.println("=== Cancelling Order: " + item + "===");
        delivery.schedule("CANCEL - " + item);
        notification.send("Order cancelled for " + item);
        System.out.println("=== Order cancelled! ===\n");
    }
}
