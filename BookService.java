import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class BookService {

    private List<Book> books;

    public BookService(List<Book> books) {
        this.books = books;
    }

    public long countBooksByAuthor(String author) {
        return books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .count();
    }

    public Set<String> getAllAuthors() {
        Set<String> authorSet = new HashSet<>();
        books.forEach(book -> authorSet.add(book.getAuthor()));
        return authorSet;
    }

    public List<String> getBooksByAuthor(String author) {
        List<String> bookTitles = new ArrayList<>();
        books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .forEach(book -> bookTitles.add(book.getTitle()));
        return bookTitles;
    }

    public List<Book> getBooksByRating(double rating) {
        List<Book> matchingBooks = new ArrayList<>();
        books.stream()
                .filter(book -> Double.compare(book.getUserRating(), rating) == 0)
                .forEach(matchingBooks::add);
        return matchingBooks;
    }

    public Map<String, Double> getBookPricesByAuthor(String author) {
        Map<String, Double> titlePriceMap = new HashMap<>();
        books.stream()
                .filter(book -> book.getAuthor().equalsIgnoreCase(author))
                .forEach(book -> titlePriceMap.put(book.getTitle(), book.getPrice()));
        return titlePriceMap;
    }
}
