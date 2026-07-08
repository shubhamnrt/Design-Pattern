public class OrderContext {
    private OrderState state;

    public OrderContext (){
        state = new PlacedState();
    }

    public void setState(OrderState state){
        this.state = state;
    }

    public void next(){
        state.next(this);
    }

    public void cancel(){
        state.cancel(this);
    }
}
