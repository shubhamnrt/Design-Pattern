public class ShippedState implements OrderState{
    @Override
    public void next(OrderContext context) {
        context.setState(new DeliveredState());
        System.out.println("Order delivered!");
    }

    @Override
    public void cancel(OrderContext context) {
        System.out.println("Cannot cancel, already shipped!");
    }
}
