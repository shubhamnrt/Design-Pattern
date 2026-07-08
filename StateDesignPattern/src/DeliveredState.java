public class DeliveredState implements OrderState{
    @Override
    public void next(OrderContext orderContext) {
        System.out.println("Order already delivered!");
    }

    @Override
    public void cancel(OrderContext orderContext) {
        System.out.println("Cannot cancel, already delivered!");
    }
}
