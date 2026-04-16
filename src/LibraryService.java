import java.util.ArrayList;

// only one library
public class LibraryService {

    private static LibraryService instance;
    private ArrayList<Book> books = new ArrayList<Book>();

    private LibraryService() {
    }

    public static LibraryService getInstance() {
        if(instance == null) {
            instance = new LibraryService();
        }
        return instance;
    }

    public void addBook(Book b) {
        books.add(b);
    }

    public Book findBook(String title) {
        for(Book b : books) {
            if(b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    public void borrowBook(String title , User user) {
        Book b = findBook(title);
        if(b != null) {
            b.borrowBook(user);
        }
        else {
            System.out.println("book not found");
        }
    }

    public void returnBook(String title) {
        Book b = findBook(title);
        if(b != null) {
            b.returnBook();
        }
        else {
            System.out.println("book not found");
        }
    }
}