public class OrderFacade {
    /*
    Facade: simple interface
    Subsystems: complex internal classes
    Client: unaware of subsystem details

    What is Facade?
    The Facade Pattern provides a simple, unified interface to a complex subsystem.

    Think of a hotel reception 🏨
    You talk to one desk, not housekeeping, kitchen, billing, and security separately.
     */


    private InventoryService inventoryService = new InventoryService();
    private PaymentService paymentService = new PaymentService();
    private ShippingService shippingService = new ShippingService();

    public void placeOrder(String productId, double amount){
        if(inventoryService.checkStock(productId)){
            paymentService.makePayment(amount);
            shippingService.shipProduct(productId);
        }

    }
}
