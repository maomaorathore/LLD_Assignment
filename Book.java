public class Book {
    private String title;
    private String author;
    private double userRating;
    private int reviews;
    private double price;
    private int year;
    private String genre;

    public Book(String title, String author, double userRating, int reviews, double price, int year, String genre) {
        this.title = title;
        this.author = author;
        this.userRating = userRating;
        this.reviews = reviews;
        this.price = price;
        this.year = year;
        this.genre = genre;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public double getUserRating() {
        return userRating;
    }

    public int getReviews() {
        return reviews;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public String getGenre() {
        return genre;
    }

    public String printDetails() {
        StringBuilder detailsBuilder = new StringBuilder();
        detailsBuilder.append("Title: ").append(title).append("\n");
        detailsBuilder.append("Author: ").append(author).append("\n");
        detailsBuilder.append("User Rating: ").append(userRating).append("\n");
        detailsBuilder.append("Reviews: ").append(reviews).append("\n");
        detailsBuilder.append("Price: $").append(String.format("%.2f", price)).append("\n");
        detailsBuilder.append("Year: ").append(year).append("\n");
        detailsBuilder.append("Genre: ").append(genre).append("\n");
        return detailsBuilder.toString();
    }
}
