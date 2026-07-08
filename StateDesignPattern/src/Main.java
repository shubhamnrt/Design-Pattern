public class Main {
    public static void main(String[] args) {
        OrderContext order = new OrderContext();
        order.next();
        order.next();
        order.cancel();
    }
}