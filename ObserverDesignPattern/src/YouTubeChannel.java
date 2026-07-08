import java.util.ArrayList;
import java.util.List;

public class YouTubeChannel implements Channel{

    private List<Subscriber> subscribers = new ArrayList<>();
    @Override
    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notifySubscribers(String videoTitle) {
        for(Subscriber s : subscribers){
            s.update(videoTitle);
        }
    }

    public void uploadVideo(String title){
        notifySubscribers(title);
    }
}
/*
    What is Observer?

    The Observer Pattern defines a one-to-many dependency so that when one object changes state, all its dependents are automatically notified.

    Think of a YouTube channel 📢
    Channel uploads a video → all subscribers get notified

    When do we use Observer?

    Use Observer when:

    Multiple objects need to react to state changes

    You want loose coupling between objects

    You’re building event-driven systems

    You don’t want polling (while(true) checking)

 */
