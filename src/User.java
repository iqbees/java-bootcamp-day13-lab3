import java.util.ArrayList;
import java.util.List;

public class User {

    private String username;
    private String email;
    private List<Media> purchasedMediaList = new ArrayList<>();
    private List<Media> shoppingCart = new ArrayList<>();

    public User(String username, String email) {
        this.username = username;
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Media> getPurchasedMediaList() {
        return purchasedMediaList;
    }

    public void setPurchasedMediaList(List<Media> purchasedMediaList) {
        this.purchasedMediaList = purchasedMediaList;
    }

    public List<Media> getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(List<Media> shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public void addToCart(Media media) {
        shoppingCart.add(media);
    }

    public void removeFromCart(Media media) {
        shoppingCart.remove(media);
    }

    public void checkout() {
        for (Media media : shoppingCart) {
            if (media instanceof Book book) {
                book.purchase(this);
            } else if (media instanceof Movie movie) {
                movie.watch(this);
            } else if (media instanceof Music music) {
                music.listen(this);
            }
        }

        shoppingCart.clear();
    }

    @Override
    public String toString() {
        return "User with username=" + username + " and email=" + email;
    }
}