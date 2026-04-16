public class LibrarianHandler extends BorrowHandler {

    @Override
    public void handle(BorrowRequest req) {
        if(req.getDays() <= 7) {
            System.out.println("Librarian:" + req.getUser().getName() + " can borrow " + req.getBookTitle() + " for " + req.getDays() + " days");
        }
        else {
            System.out.println("Librarian: i cant approve " + req.getDays() + " days sending to manager");
            if(next != null)
                next.handle(req);
        }
    }
}
