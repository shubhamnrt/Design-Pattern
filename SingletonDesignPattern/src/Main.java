public class Main {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        logger1.log("Application started");
        logger2.log("Same instance used");

        System.out.println("Are both instances same? " + (logger1 == logger2));
    }
}
