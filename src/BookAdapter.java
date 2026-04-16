// this class convert external book to our book system
public class BookAdapter extends Book {

    private ExternalBookData externalData;

    public BookAdapter(ExternalBookData externalData) {
        super(externalData.getBookTitle());
        this.externalData = externalData;
    }
    public String getAuthorName() {
        return externalData.getAuthorName();
    }

    public int getYear() {
        return externalData.getYear();
    }

    public boolean isBorrowable() {
        return externalData.isBorrowable();
    }

    @Override
    public void borrowBook(User user) {
        if (!isBorrowable()) {
            System.out.println("\"" + getTitle() + "\" is not available for borrowing.");
            return;
        }
        System.out.println(user.getName() + " borrowed \"" + getTitle()
                + "\" by " + getAuthorName() + " (" + getYear() + ")");
    }
}
