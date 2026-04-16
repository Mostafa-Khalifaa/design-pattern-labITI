public class User implements BookObserver {

    String name;
    private boolean isPremium;

    public User(String name) {
        this.name = name;
        isPremium = false;
    }

    public User(String name , boolean isPremium) {
        this.name = name;
        this.isPremium = isPremium;
    }

    public String getName() {
        return name;
    }

    public boolean isPremium() { return isPremium; }

    public void setName(String name) { this.name = name; }

    public void setPremium(boolean premium) { isPremium = premium; }

    // this called when book is returned
    @Override
    public void update(Book b) {
        System.out.println("notification: hey " + name + " book " + b.getTitle() + " is available now!");
    }
}