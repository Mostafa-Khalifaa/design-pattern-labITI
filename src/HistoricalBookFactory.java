public class HistoricalBookFactory extends BookFactory {

    @Override
    public Book createBook(String title) {
        return new HistoricalBook(title);
    }
}