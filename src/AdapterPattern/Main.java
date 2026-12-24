package AdapterPattern;

public class Main {
    public static void main(String[] args) {
        MediaPlayer player = new MediaAdapter();

        player.play("mp4", "movie.mp4");
    }
}
