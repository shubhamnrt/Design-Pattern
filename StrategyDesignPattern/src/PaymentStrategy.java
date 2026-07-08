public interface PaymentStrategy {

    void pay(int amount);
}
/*
    What is Strategy?

    The Strategy Pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable at runtime.

    Think of payment methods 💳
    Same checkout → Card / UPI / Wallet
    Algorithm changes, client code doesn’t.

            When do we use Strategy?

    Use Strategy when:

    You see multiple if-else or switch blocks

    You want to choose behavior at runtime

    You want to follow Open/Closed Principle

    Algorithms differ but goal is same

 */