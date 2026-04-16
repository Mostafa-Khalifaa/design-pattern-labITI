public class LibraryFacade {

    private LibraryService libraryService;
    private BorrowHandler chain; 

    public LibraryFacade() {
        this.libraryService = LibraryService.getInstance();
        LibrarianHandler librarian = new LibrarianHandler();
        ManagerHandler manager = new ManagerHandler();
        DirectorHandler director = new DirectorHandler();
        librarian.setNext(manager);
        manager.setNext(director);

        this.chain = librarian;
    }
    public void addBook(Book book) {
        libraryService.addBook(book);
        System.out.println("Book added: " + book.getTitle());
    }
    public void borrowBook(String title, User user) {
        libraryService.borrowBook(title, user);
    }
    public void returnBook(String title) {
        libraryService.returnBook(title);
    }
    public void requestBorrow(String title, User user, int days) {
        BorrowRequest request = new BorrowRequest(user, title, days);
        chain.handle(request);
    }
    public void subscribeToBook(String title, User user) {
        Book book = libraryService.findBook(title);
        if (book != null) {
            book.addObserver(user);
            System.out.println(user.getName() + " subscribed to \"" + title + "\"");
        } else {
            System.out.println("Book not found: " + title);
        }
    }
    public void borrowPremium(String title, User user) {
        Book book = libraryService.findBook(title);
        if (book == null) {
            System.out.println("Book not found.");
            return;
        }
        PremiumBookDecorator premiumBook = new PremiumBookDecorator(book);
        premiumBook.borrowBook(user);
    }
}
