package AdapterPattern;

class MediaAdapter implements MediaPlayer {
    private AdvancedMediaPlayer player;

    public MediaAdapter() {
        player = new AdvancedMediaPlayer();
    }

    @Override
    public void play(String audioType, String fileName) {
        if ("mp4".equalsIgnoreCase(audioType)) {
            player.playMp4(fileName);
        } else {
            throw new IllegalArgumentException("Unsupported audio type: " + audioType);
        }
    }
}
