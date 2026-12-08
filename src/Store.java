import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

public class Store {

    private static List<User> users = new ArrayList<>();
    private static List<Media> mediaList = new ArrayList<>();

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Novel objects
        Novel novel1 = new Novel(
                "The Hobbit",
                "J.R.R. Tolkien",
                "9780547928227",
                45.99,
                5,
                "Fantasy"
        );

        Novel novel2 = new Novel(
                "1984",
                "George Orwell",
                "9780451524935",
                39.99,
                7,
                "Dystopian"
        );

        // AcademicBook objects
        AcademicBook academicBook1 = new AcademicBook(
                "Clean Code",
                "Robert C. Martin",
                "9780132350884",
                120.00,
                20,
                "Software Engineering"
        );

        AcademicBook academicBook2 = new AcademicBook(
                "Introduction to Algorithms",
                "Thomas H. Cormen",
                "9780262046305",
                180.00,
                10,
                "Computer Science"
        );

        // Book object
        Book book1 = new Book(
                "The Alchemist",
                "Paulo Coelho",
                "9780061122415",
                35.00,
                20
        );

        // Movie objects
        Movie movie1 = new Movie(
                "Inception",
                "Christopher Nolan",
                "MOV001",
                55.00,
                148
        );

        Movie movie2 = new Movie(
                "Interstellar",
                "Christopher Nolan",
                "MOV002",
                60.00,
                169
        );

        // Music objects
        Music music1 = new Music(
                "Random Access Memories",
                "Daft Punk",
                "MUS001",
                30.00,
                "Daft Punk"
        );

        Music music2 = new Music(
                "Thriller",
                "Michael Jackson",
                "MUS002",
                25.00,
                "Michael Jackson"
        );

        // add them to the list
        addMedia(novel1);
        addMedia(novel2);
        addMedia(academicBook1);
        addMedia(academicBook2);
        addMedia(book1);
        addMedia(movie1);
        addMedia(movie2);
        addMedia(music1);
        addMedia(music2);

        // adding users
        User user1 = new User("basem", "basem@gmail.com");
        User user2 = new User("ahmed", "ahmed@gmail.com");
        User user3 = new User("osama", "osama@gmail.com");

        addUser(user1);
        addUser(user2);
        addUser(user3);

        System.out.println("======================");
        System.out.println("Welcome to our Online Store");
        System.out.println("We sell books, movies, musics");
        System.out.println("======================");

        System.out.print("Please enter your username: ");
        String username = in.nextLine();

        User loggedInUser = getUserByUsername(username);

        if (loggedInUser == null) {
            System.out.println("Log in failed.");
            return;
        }

        System.out.println("Welcome, " + username + "!");

        boolean keepRunning = true;
        while (keepRunning) {
            System.out.println("What do you want to do?");
            System.out.println("1. Leave a review");
            System.out.println("2. Calculate average rating");
            System.out.println("3. Add item to cart");
            System.out.println("4. Remove item from cart");
            System.out.println("5. Checkout");
            System.out.println("6. Show all users");
            System.out.println("7. Show all medias");
            System.out.println("8. Get music recommendations");
            System.out.println("9. Get movie recommendations");
            System.out.println("10. Get best seller books");
            System.out.println("11. To Exit");

            System.out.print("Choose an option: ");
            int option;
            try {
                option = in.nextInt();
                in.nextLine();
            } catch (InputMismatchException e) {
                System.out.println("Invalid option.");
                return;
            }

            switch (option) {
                case 1: {
                    System.out.print("Enter the book title: ");
                    String bookTitle = in.nextLine();

                    Book book = searchBook(bookTitle);

                    if (book == null) {
                        System.out.println("There's no book with this name.");
                    } else {
                        System.out.print("Enter the rating: ");
                        int rating;
                        try {
                            rating = in.nextInt();
                            in.nextLine();
                        } catch (InputMismatchException e) {
                            System.out.println("Invalid rating.");
                            continue;
                        }

                        System.out.print("Any comments to add? ");
                        String comments = in.nextLine();

                        Review review = new Review(username, rating, comments);

                        book.addReview(review);

                        System.out.println("Your review has been added");
                    }
                    break;
                }
                case 2: {
                    System.out.print("Enter the book title: ");
                    String bookTitle = in.nextLine();

                    Book book = searchBook(bookTitle);

                    if (book == null) {
                        System.out.println("There's no book with this name.");
                    } else {
                        System.out.println("Average rating: " + book.getAverageRating());
                    }
                    break;
                }
                case 3: {
                    System.out.print("Enter the book title: ");
                    String bookTitle = in.nextLine();

                    Book book = searchBook(bookTitle);

                    if (book == null) {
                        System.out.println("There's no book with this name.");
                    } else {
                        loggedInUser.addToCart(book);
                        System.out.println("You added " + book.getTitle() + " to the cart");
                    }
                    break;
                }
                case 4: {
                    System.out.print("Enter the book title: ");
                    String bookTitle = in.nextLine();

                    Book book = searchBook(bookTitle);

                    if (book == null) {
                        System.out.println("There's no book with this name.");
                    } else {
                        loggedInUser.removeFromCart(book);
                        System.out.println("You removed " + book.getTitle() + " from the cart");
                    }
                    break;
                }
                case 5: {
                    if (loggedInUser.getShoppingCart().isEmpty()) {
                        System.out.println("Your cart is empty.");
                        break;
                    }

                    loggedInUser.checkout();

                    System.out.println("You purchased these items:");
                    for (Media media : user1.getPurchasedMediaList()) {
                        System.out.println(" - " + media.getTitle());
                    }
                    break;
                }
                case 6: {
                    displayUsers();
                    break;
                }
                case 7: {
                   displayMedias();
                   break;
                }
                case 8: {
                    System.out.print("Enter the title of the music you liked: ");
                    String musicTitle = in.nextLine();

                    Music music = searchMusic(musicTitle);

                    if (music == null) {
                        System.out.println("There's no music with this name.");
                    } else {
                        System.out.println("We recommend you to listen to these musics: " + music.generatePlaylist(getMusicList()));
                    }
                    break;
                }
                case 9: {
                    System.out.print("Enter the title of the movie you liked: ");
                    String movieTitle = in.nextLine();

                    Movie movie = searchMovie(movieTitle);

                    if (movie == null) {
                        System.out.println("There's no movie with this name.");
                    } else {
                        System.out.println("We recommend you to watch these movies: " + movie.recommendSimilarMovies(getMovieList()));
                    }
                    break;
                }
                case 10: {
                    List<Book> bestsellers = getBestSellerBooks();
                    System.out.println("Best seller books: " + bestsellers);
                    break;
                }
                case 11:
                    keepRunning = false;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        System.out.println("Goodbye! Hope you enjoyed.");
        System.out.println("=========================");
    }

    public static void addUser(User user) {
        users.add(user);
    }

    public static void displayUsers() {
        System.out.println("======================");
        System.out.println("Users:");
        System.out.println("======================");

        for (int i = 0; i < users.size(); i++) {
            System.out.println((i + 1) + ". " + users.get(i).toString());
        }

        System.out.println("======================");
    }

    public static void addMedia(Media media) {
        mediaList.add(media);
    }

    public static void displayMedias() {
        System.out.println("======================");
        System.out.println("Medias:");
        System.out.println("======================");

        for (int i = 0; i < mediaList.size(); i++) {
            System.out.println((i + 1) + ". " + mediaList.get(i).toString());
        }

        System.out.println("======================");
    }

    public static Book searchBook(String title) {
        for (Media media : mediaList) {
            if (media instanceof Book book && book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }
        return null;
    }

    public static Music searchMusic(String title) {
        for (Media media : mediaList) {
            if (media instanceof Music music && music.getTitle().equalsIgnoreCase(title)) {
                return music;
            }
        }
        return null;
    }

    public static List<Music> getMusicList() {
        List<Music> musicList = new ArrayList<>();
        for (Media media : mediaList) {
            if (media instanceof Music music) {
                musicList.add(music);
            }
        }
        return musicList;
    }

    public static Movie searchMovie(String title) {
        for (Media media : mediaList) {
            if (media instanceof Movie movie && movie.getTitle().equalsIgnoreCase(title)) {
                return movie;
            }
        }
        return null;
    }

    public static List<Movie> getMovieList() {
        List<Movie> movieList = new ArrayList<>();
        for (Media media : mediaList) {
            if (media instanceof Movie movie) {
                movieList.add(movie);
            }
        }
        return movieList;
    }

    public static List<Book> getBookList() {
        List<Book> bookList = new ArrayList<>();
        for (Media media : mediaList) {
            if (media instanceof Book book) {
                bookList.add(book);
            }
        }
        return bookList;
    }

    public static List<Book> getBestSellerBooks() {
        List<Book> bestsellers = new ArrayList<>();
        for (Book book : getBookList()) {
            if (book.isBestseller()) {
                bestsellers.add(book);
            }
        }
        return bestsellers;
    }

    public static User getUserByUsername(String username) {
        for (User user : users) {
            if (user.getUsername().equals(username)) {
                return user;
            }
        }
        return null;
    }
}