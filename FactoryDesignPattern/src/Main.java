public class Main {
    public static void main(String[] args) {
        NotificationFactory factory = new NotificationFactory();

        Notification email = factory.createNotification("EMAIL");
        email.notifyUser("Your order has been shipped.");

        Notification sms = factory.createNotification("SMS");
        sms.notifyUser("Your OTP is 482913.");

        Notification push = factory.createNotification("PUSH");
        push.notifyUser("You have a new message.");
    }
}
