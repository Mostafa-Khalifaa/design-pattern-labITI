import java.util.ArrayList;

public class Book implements BookInterface {

    private String title;
    private boolean isAvailable;
    private int days = 7; 

    // list users who wait for this book
    ArrayList<BookObserver> waitingUsers = new ArrayList<BookObserver>();

    public Book(String title) {
        this.title = title;
        isAvailable = true;
    }

    public String getTitle() { return title; }

    public boolean isAvailable() { return isAvailable; }

    public int getDays() { return days; }

    public void setDays(int days) { this.days = days; }

    public void addObserver(BookObserver o) {
        waitingUsers.add(o);
    }

    public void removeObserver(BookObserver o) {
        waitingUsers.remove(o);
    }

    // tell all waiting users the book is back
    public void notifyall2() {
        for(int i = 0; i < waitingUsers.size(); i++) {
            waitingUsers.get(i).update(this);
        }
    }

    @Override
    public void borrowBook(User user) {
        if(isAvailable == true) {
            isAvailable = false;
            System.out.println(user.getName() + " borrowed " + title + " for " + days + " days");
        }
        else {
            System.out.println(title + " is not available");
        }
    }

    @Override
    public void returnBook() {
        isAvailable = true;
        System.out.println(title + " returned");
        notifyall2();
    }
}