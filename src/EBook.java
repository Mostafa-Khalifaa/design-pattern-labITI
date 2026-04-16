// for premium users
public class EBook extends Book {

    public EBook(String title) {
        super(title);
    }

    @Override
    public void borrowBook(User user) {
        if(user.isPremium() == false) {
            System.out.println("sorry " + user.getName() + " for spacific users");
            return;
        }
        System.out.println(user.getName() + " borrowed ebook: " + getTitle());
    }
}