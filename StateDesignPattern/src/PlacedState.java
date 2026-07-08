public class PlacedState implements OrderState{
    @Override
    public void next(OrderContext context) {
        context.setState(new ShippedState());
        System.out.println("Order shipped!");
    }

    @Override
    public void cancel(OrderContext context) {
        System.out.println("Cannot cancel, already shipped!");
    }
}
