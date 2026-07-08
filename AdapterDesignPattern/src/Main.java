public class Main {
    public static void main(String[] args) {
        PaymentProcessor paymentProcessor = new PaytmAdapter(new Paytm());
        paymentProcessor.processPayment(10);
//        System.out.println("Hello world!");
    }
}