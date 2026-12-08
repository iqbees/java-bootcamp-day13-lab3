import java.util.ArrayList;
import java.util.List;

public class Music extends Media {

    private String artist;

    public Music(String title, String auteur, String isbn, double price, String artist) {
        super(title, auteur, isbn, price);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public void setArtist(String artist) {
        this.artist = artist;
    }

    public void listen(User user) {
        user.getPurchasedMediaList().add(this);
    }

    public List<Music> generatePlaylist(List<Music> musicCatalog) {
        List<Music> similarSongs = new ArrayList<>();
        for (Music music : musicCatalog) {
            // the first check to exclude this music from the recommendation list
            if (!music.getTitle().equalsIgnoreCase(getTitle()) && music.getArtist().equalsIgnoreCase(artist)) {
                similarSongs.add(music);
            }
        }
        return similarSongs;
    }

    @Override
    public String getMediaType() {
        if (getPrice() >= 10) {
            return "Premium Music";
        } else {
            return "Music";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", artist=" + artist;
    }
}