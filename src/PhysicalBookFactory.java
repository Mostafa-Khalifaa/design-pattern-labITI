public class PhysicalBookFactory extends BookFactory {

    @Override
    public Book createBook(String title) {
        return new PhysicalBook(title);
    }
}