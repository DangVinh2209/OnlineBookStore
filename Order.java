public class Order {
    int orderID;
    String customerName;
    String address;
    ListofBooks Books;
    Order next=null;

    Order(int id, String name, String address, ListofBooks Books) {
        this.orderID = id;
        this.customerName = name;
        this.address = address;
        this.Books = Books;
    }
}