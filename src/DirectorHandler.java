public class DirectorHandler extends BorrowHandler {

    @Override
    public void handle(BorrowRequest req) {
        if(req.getDays() >= 15) {
            System.out.println("Director: approved " + req.getUser().getName() + " for " + req.getDays() + " days");
        }
        else {
            System.out.println("something wrong");
        }
    }
}