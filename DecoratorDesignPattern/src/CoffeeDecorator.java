abstract class CoffeeDecorator implements Coffee{

    protected Coffee coffee;
    public CoffeeDecorator(Coffee coffee){
        this.coffee = coffee;
    }
}
    /*
    What is Decorator?

    The Decorator Pattern lets you add new behavior to an object dynamically without changing its existing code.

    Think of it like dressing up 👕
    Same person → jacket → scarf → cap
    You’re adding features, not changing the person.


    When do we use Decorator?
    Use Decorator when:
    You want to add responsibilities at runtime
    Inheritance would lead to class explosion
    You want to follow Open/Closed Principle

    Coffee
     ├─ MilkCoffee
     ├─ SugarCoffee
     ├─ MilkSugarCoffee
     ├─ MilkSugarCreamCoffee


    */
