public class Main {
    public static void main(String[] args) {
        YouTubeChannel youTubeChannel = new YouTubeChannel();

        Subscriber s1 = new User("Ankit");
        Subscriber s2 = new User("Aman");
        Subscriber s3 = new User("Vikram");


        youTubeChannel.subscribe(s1);
        youTubeChannel.subscribe(s2);
        youTubeChannel.subscribe(s3);

        youTubeChannel.uploadVideo("Observer Pattern Explained");
    }
}