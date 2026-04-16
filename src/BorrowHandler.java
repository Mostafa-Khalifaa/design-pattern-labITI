public abstract class BorrowHandler {

    protected BorrowHandler next;

    public void setNext(BorrowHandler next) {
        this.next = next;
    }

    public abstract void handle(BorrowRequest req);
}