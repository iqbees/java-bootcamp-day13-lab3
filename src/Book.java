import java.util.ArrayList;
import java.util.List;

public class Book extends Media {

    private int stock;
    private List<Review> reviews;

    public Book(String title, String auteur, String isbn, double price, int stock) {
        super(title, auteur, isbn, price);
        this.stock = stock;
        this.reviews = new ArrayList<>();
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<Review> getReviews() {
        return reviews;
    }

    public void setReviews(List<Review> reviews) {
        this.reviews = reviews;
    }

    public void addReview(Review review) {
        reviews.add(review);
    }

    public double getAverageRating() {
        if (reviews.isEmpty()) {
            return 0;
        }

        int sum = 0;
        for (Review review : reviews) {
            sum += review.getRating();
        }

        return (double) sum / reviews.size();
    }

    public void purchase(User user) {
        if (stock <= 0) {
            System.out.println("Couldn't purchase " + getTitle() + ", because it is out of stock.");
            return;
        }

        user.getPurchasedMediaList().add(this);
        stock--;
    }

    public boolean isBestseller() {
        return getAverageRating() >= 4.5;
    }

    public void restock(int quantity) {
        stock += quantity;

        System.out.println("Added " + quantity + "x " + getTitle() + " to the stock. Currently in the stock: " + stock);
    }

    @Override
    public String getMediaType() {
        if (isBestseller()) {
            return "Bestselling Book";
        } else {
            return "Book";
        }
    }

    @Override
    public String toString() {
        return super.toString() + ", stock=" + stock;
    }
}