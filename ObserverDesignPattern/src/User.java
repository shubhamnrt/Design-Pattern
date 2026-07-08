public class User implements Subscriber{
    private String name;

    public User(String name){
        this.name=name;
    }
    @Override
    public void update(String videoTitle) {
        System.out.println(name + " notified : New Video -> " + videoTitle);
    }
}
