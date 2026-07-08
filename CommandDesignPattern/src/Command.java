public interface Command {
/*
    What is Command?

    The Command Pattern encapsulates a request as an object, allowing you to parameterize clients, queue requests, and support undo/redo.

    Think of a TV remote 📺
    Button → Command → TV
    The button doesn’t know how the TV works.

    When do we use Command?

    Use Command when:

    You want to decouple sender from receiver

    You need undo / redo

    You want to queue or log requests

    You want to treat commands as first-class objects

    Problem Without Command
    remote.turnOnTV();
    remote.setVolume();
    remote.changeChannel();


    ❌ Remote tightly coupled to TV
    ❌ Hard to add undo/redo
    ❌ Hard to extend

    Command Solves This
    Invoker → Command → Receiver
 */
    void execute();
}
