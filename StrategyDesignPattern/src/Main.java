public class Main {
    public static void main(String[] args) {
        PaymentContext paymentContext = new PaymentContext(new UpiPayment());

        paymentContext.pay(50);
    }
}