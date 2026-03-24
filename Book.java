public class Book {
    int bookID;
    String title;
    String author;
    int quantity;
    Book next = null;

    Book(int bookID, String title, String author, int quantity) {
        this.bookID = bookID;
        this.title = title;
        this.author = author;
        this.quantity = quantity;
    }
}
