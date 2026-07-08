public class PaymentContext {
    private PaymentStrategy strategy;

    public PaymentContext (PaymentStrategy paymentStrategy){
        this.strategy = paymentStrategy;
    }

    public void pay(int amount){
        strategy.pay(amount);
    }
}
