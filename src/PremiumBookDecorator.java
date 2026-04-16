// decorator add extra days for premium
public class PremiumBookDecorator implements BookInterface {

    private Book book;

    public PremiumBookDecorator(Book book) {
        this.book = book;
    }

    @Override
    public void borrowBook(User user) {
        int oldDays = book.getDays();
        book.setDays(oldDays + 10); // add 10 extra days
        System.out.println("premium total days = " + book.getDays());
        book.borrowBook(user);
    }

    @Override
    public void returnBook() {
        book.returnBook();
    }

    public Book getBook() {
        return book;
    }
}