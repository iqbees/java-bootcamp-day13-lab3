import java.util.ArrayList;
import java.util.List;

public class Movie extends Media {

    private int duration;

    public Movie(String title, String auteur, String isbn, double price, int duration) {
        super(title, auteur, isbn, price);
        this.duration = duration;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public void watch(User user) {
        user.getPurchasedMediaList().add(this);
    }

    public List<Movie> recommendSimilarMovies(List<Movie> movieCatalog) {
        List<Movie> recommendedMovies = new ArrayList<>();
        for (Movie movie : movieCatalog) {
            // the first check to exclude this movie from the recommendation list
            if (!movie.getTitle().equalsIgnoreCase(getTitle()) && movie.getAuteur().equalsIgnoreCase(getAuteur())) {
                recommendedMovies.add(movie);
            }
        }
        return recommendedMovies;
    }

    @Override
    public String getMediaType() {
        if (duration >= 120) {
            return "Long Movie";
        } else {
            return "Movie";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", duration=" + duration;
    }
}