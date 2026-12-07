package dto;

public class Album extends Product {
    private int tracks;
    private int playTime;

    public Album() {}

    public Album(String title, String author, int price, int tracks, int playTime) {
        super(ProductType.ALBUM,title, author, price);
        this.tracks = tracks;
        this.playTime = playTime;
    }

    public int getTracks() {
        return tracks;
    }

    public void setTracks(int tracks) {
        this.tracks = tracks;
    }

    public int getPlayTime() {
        return playTime;
    }

    public void setPlayTime(int playTime) {
        this.playTime = playTime;
    }

    @Override
    public String toString() {
        return super.toString() + ", 트랙: " + this.tracks + "곡, 재생시간: " + this.playTime;
    }
}
