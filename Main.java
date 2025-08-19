import java.util.*;

public class Main {
    private static final Scanner INPUT_SCANNER = new Scanner(System.in);
    private static final int MAX_DISPLAY_BOOKS = 50;
    
    public static void main(String[] args) {
        String csvFilePath = (args.length > 0) ? args[0] : "bestsellers with categories.csv";
        List<Book> bookData = DatasetReader.readBooks(csvFilePath);
        BookService bookService = new BookService(bookData);
        
        runApplicationLoop(bookService, bookData);
        INPUT_SCANNER.close();
    }
    
    private static void runApplicationLoop(BookService bookService, List<Book> bookData) {
        boolean continueRunning = true;
        
        while (continueRunning) {
            showMainMenu(bookData.size());
            String selectedOption = INPUT_SCANNER.nextLine().trim();
            
            if ("0".equals(selectedOption)) {
                continueRunning = false;
            } else {
                processUserSelection(selectedOption, bookService, bookData);
                waitForUserInput();
            }
        }
    }
    
    private static void showMainMenu(int totalRecords) {
        System.out.println("Dataset loaded: " + totalRecords + " records");
        System.out.println("Choose option:");
        System.out.println("1. Total number of books by an author");
        System.out.println("2. List all authors");
        System.out.println("3. Names of all the books by an author");
        System.out.println("4. Books with a given user rating");
        System.out.println("5. Names and prices of all books by an author");
        System.out.println("6. Print details of all books (first 50)");
        System.out.println("0. Exit");
    }
    
    private static void processUserSelection(String option, BookService bookService, List<Book> bookData) {
        switch (option) {
            case "1":
                executeCountBooksByAuthor(bookService);
                break;
            case "2":
                executeListAllAuthors(bookService);
                break;
            case "3":
                executeGetBooksByAuthor(bookService);
                break;
            case "4":
                executeGetBooksByRating(bookService);
                break;
            case "5":
                executeGetBookPricesByAuthor(bookService);
                break;
            case "6":
                executePrintAllBooks(bookData);
                break;
            default:
                System.out.println("Invalid option");
                break;
        }
    }
    
    private static void executeCountBooksByAuthor(BookService bookService) {
        System.out.println("Enter author name:");
        String targetAuthor = INPUT_SCANNER.nextLine();
        long totalBooks = bookService.countBooksByAuthor(targetAuthor);
        System.out.println(totalBooks);
    }
    
    private static void executeListAllAuthors(BookService bookService) {
        Set<String> allAuthors = bookService.getAllAuthors();
        allAuthors.forEach(System.out::println);
    }
    
    private static void executeGetBooksByAuthor(BookService bookService) {
        System.out.println("Enter author name:");
        String targetAuthor = INPUT_SCANNER.nextLine();
        List<String> authorBooks = bookService.getBooksByAuthor(targetAuthor);
        authorBooks.forEach(System.out::println);
    }
    
    private static void executeGetBooksByRating(BookService bookService) {
        System.out.println("Enter rating (e.g. 4.7):");
        String ratingText = INPUT_SCANNER.nextLine();
        double desiredRating = parseRatingInput(ratingText);
        
        List<Book> booksWithRating = bookService.getBooksByRating(desiredRating);
        booksWithRating.forEach(book -> System.out.println(book.printDetails()));
    }
    
    private static double parseRatingInput(String input) {
        try {
            return Double.parseDouble(input);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }
    
    private static void executeGetBookPricesByAuthor(BookService bookService) {
        System.out.println("Enter author name:");
        String targetAuthor = INPUT_SCANNER.nextLine();
        Map<String, Double> authorBookPrices = bookService.getBookPricesByAuthor(targetAuthor);
        
        authorBookPrices.entrySet().forEach(entry -> 
            System.out.printf("%s : $%.2f\n", entry.getKey(), entry.getValue()));
    }
    
    private static void executePrintAllBooks(List<Book> allBooks) {
        int booksToShow = Math.min(allBooks.size(), MAX_DISPLAY_BOOKS);
        for (int i = 0; i < booksToShow; i++) {
            System.out.println(allBooks.get(i).printDetails());
        }
    }
    
    private static void waitForUserInput() {
        System.out.println("Press Enter to continue...");
        INPUT_SCANNER.nextLine();
    }
}
