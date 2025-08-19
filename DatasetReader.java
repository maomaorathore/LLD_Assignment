import java.io.*;
import java.util.*;

public class DatasetReader {
    public static List<Book> readBooks(String path) {
        List<Book> bookCollection = new ArrayList<>();
        String fileToRead = determineFileToRead(path);
        
        if (fileToRead == null) {
            return bookCollection;
        }
        
        try (BufferedReader fileReader = new BufferedReader(new FileReader(fileToRead))) {
            if (fileReader.readLine() == null) {
                return bookCollection;
            }
            
            String dataLine;
            while ((dataLine = fileReader.readLine()) != null) {
                Book bookFromLine = createBookFromLine(dataLine);
                if (bookFromLine != null) {
                    bookCollection.add(bookFromLine);
                }
            }
        } catch (IOException exception) {
            System.err.println("Error reading file: " + exception.getMessage());
        }
        
        return bookCollection;
    }
    
    private static String determineFileToRead(String providedPath) {
        String[] candidateFiles = {"data.csv", "bestsellers with categories.csv", "bestsellers.csv", "books.csv", providedPath};
        
        for (String fileName : candidateFiles) {
            if (fileName != null && new File(fileName).isFile()) {
                return fileName;
            }
        }
        
        return (providedPath != null && new File(providedPath).isFile()) ? providedPath : null;
    }
    
    private static Book createBookFromLine(String csvLine) {
        List<String> fields = parseCSVLine(csvLine);
        if (fields.size() < 7) {
            return null;
        }
        
        String title = fields.get(0).trim();
        String author = fields.get(1).trim();
        double userRating = safeParseDouble(fields.get(2).trim());
        int reviews = safeParseInt(fields.get(3).trim());
        double price = safeParseDouble(fields.get(4).replaceAll("\\$", "").trim());
        int year = safeParseInt(fields.get(5).trim());
        String genre = fields.get(6).trim();
        
        return new Book(title, author, userRating, reviews, price, year, genre);
    }

    private static double safeParseDouble(String text) {
        if (text == null || text.isEmpty()) {
            return 0.0;
        }
        try {
            return Double.parseDouble(text);
        } catch (NumberFormatException e) {
            return 0.0;
        }
    }

    private static int safeParseInt(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            return 0;
        }
    }

    private static List<String> parseCSVLine(String line) {
        List<String> result = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean insideQuotes = false;
        
        int i = 0;
        while (i < line.length()) {
            char ch = line.charAt(i);
            
            if (ch == '"') {
                if (insideQuotes && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (ch == ',' && !insideQuotes) {
                result.add(field.toString());
                field.setLength(0);
            } else {
                field.append(ch);
            }
            i++;
        }
        
        result.add(field.toString());
        return result;
    }
}
