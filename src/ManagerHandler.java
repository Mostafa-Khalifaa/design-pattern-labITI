// manager handle up to 14
public class ManagerHandler extends BorrowHandler {

    @Override
    public void handle(BorrowRequest req) {
        if(req.getDays() <= 14) {
            System.out.println("Manager: approved " + req.getUser().getName() + " for " + req.getDays() + " days");
        }
        else {
            System.out.println("too many days");
            if(next != null)
                next.handle(req);
        }
    }
}