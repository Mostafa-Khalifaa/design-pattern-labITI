// hold the borrow request info
public class BorrowRequest {

    User user;
    String bookTitle;
    int days;

    public BorrowRequest(User user , String bookTitle , int days) {
        this.user = user;
        this.bookTitle = bookTitle;
        this.days = days;
    }

    public User getUser() { return user; }
    public String getBookTitle() { return bookTitle; }
    public int getDays() { return days; }
}