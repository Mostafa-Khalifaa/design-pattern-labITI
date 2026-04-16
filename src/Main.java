public class Main {
    public static void main(String[] args) {

        System.out.println("========== Library Service ==========");
        LibraryService lib1 = LibraryService.getInstance();
        LibraryService lib2 = LibraryService.getInstance();
        System.out.println(" is Same? " + (lib1 == lib2));

        System.out.println("\n========== Book Factories ==========");
        BookFactory physicalFactory = new PhysicalBookFactory();
        BookFactory eBookFactory = new EBookFactory();
        BookFactory historicalFactory = new HistoricalBookFactory();

        Book physicalBook = physicalFactory.createBook("Harry Potter");
        Book ebook = eBookFactory.createBook("Clean Code");
        Book historicalBook = historicalFactory.createBook("Sapiens");

        lib1.addBook(physicalBook);
        lib1.addBook((Book) ebook);
        lib1.addBook(historicalBook);

        User mostafa = new User("mostafa", false);
        User sara = new User("sara", true);

        physicalBook.borrowBook(mostafa);
        historicalBook.borrowBook(sara);

        System.out.println("\n========== Premium Book ==========");
        Book book2 = physicalFactory.createBook("art of war");
        lib1.addBook(book2);
        PremiumBookDecorator premiumBook = new PremiumBookDecorator(book2);
        premiumBook.borrowBook(sara);

        System.out.println("\n========== EBook ==========");
        ebook.borrowBook(mostafa);
        ebook.borrowBook(sara);

        System.out.println("\n========== Borrow Request ==========");
        LibrarianHandler librarian = new LibrarianHandler();
        ManagerHandler manager = new ManagerHandler();
        DirectorHandler director = new DirectorHandler();

        librarian.setNext(manager);
        manager.setNext(director);
        librarian.handle(new BorrowRequest(mostafa, "Harry Potter", 5));
        librarian.handle(new BorrowRequest(sara, "Clean Code", 10));
        librarian.handle(new BorrowRequest(mostafa, "Sapiens", 20));

        System.out.println("\n========== Facade ==========");
        LibraryFacade facade = new LibraryFacade();

        Book newBook = physicalFactory.createBook("The Alchemist");
        facade.addBook(newBook);
        facade.borrowBook("The Alchemist", mostafa);
        facade.returnBook("The Alchemist");
        facade.requestBorrow("Harry Potter", mostafa, 7);
        facade.requestBorrow("Sapiens", sara, 16);

        System.out.println("\n========== External Book ==========");
        ExternalBookData jsonBook = new ExternalBookData("Design Patterns", true, "Erich Gamma", 1994);
        BookAdapter adaptedBook = new BookAdapter(jsonBook);
        lib1.addBook(adaptedBook);

        System.out.println("Adapted book title: " + adaptedBook.getTitle());
        System.out.println("Author: " + adaptedBook.getAuthorName());
        adaptedBook.borrowBook(sara);

        System.out.println("\n========== User Notifications==========");
        Book observedBook = physicalFactory.createBook("The Great Gatsby");
        lib1.addBook(observedBook);

        User ali = new User("mostafa");
        User mona = new User("Mona");
        observedBook.addObserver(ali);
        observedBook.addObserver(mona);
        observedBook.borrowBook(mostafa);
        observedBook.returnBook();
    }
}
