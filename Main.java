import java.util.Scanner;
//import javax.swing.text.View;
public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        Data data = new Data();
        ListofBooks existingBooks = data.loadFromCSV();
        ListofBooks Cart = new ListofBooks();
        int CartBookid=1;
        QueueOrders queueOrders= new QueueOrders();
        int Orderid=1;
        do {
            System.out.println("\n==============================");
            System.out.println("📚 BOOK MANAGEMENT SYSTEM");
            System.out.println("==============================");
            System.out.println("1️⃣  View Available Books at Store");
            System.out.println("2️⃣  Add Book To Inventory");
            System.out.println("3  Add Book to Cart");
            System.out.println("4  Place Order");
            System.out.println("5  Display Queue");
            System.out.println("6  Confirm Order in Queue");
            System.out.println("7  Search book by title");
            System.out.println("0️⃣  Exit");
            System.out.println("------------------------------");
            System.out.print("👉 Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine(); // clear buffer
            
            switch (choice) {
                case 1:
                    System.out.println("\n📖 List of Books:");
                    existingBooks.displayBooks();
                    int Viewchoice;
                    do {
                        System.out.println("1️⃣  Sort Books by Title");
                        System.out.println("2️⃣  Sort Books by Author");
                        System.out.println("0️⃣  Exit");
                        System.out.print("👉 Enter your choice: ");
                        Viewchoice = sc.nextInt();
                        sc.nextLine(); // clear buffer
                        switch (Viewchoice) {
                            case 0:
                                System.out.println("\n👋 Exiting program...");
                                break;
                            case 1:
                                existingBooks.head=existingBooks.sortBooksbyTitle(existingBooks.head);
                                existingBooks.displayBooks();
                                existingBooks=data.loadFromCSV();
                                break;
                            case 2:
                                existingBooks.head=existingBooks.sortBooksbyAuthor(existingBooks.head);
                                existingBooks.displayBooks();
                                existingBooks=data.loadFromCSV();
                                break;

                            default:
                                System.out.println("❌ Invalid choice. Try again!");
                                break;
                        }
                    }
                    while (Viewchoice !=0);
                    break;

                case 2:
                    System.out.print("➕ Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("➕ Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("➕ Enter Genre: ");
                    String genre = sc.nextLine();

                    System.out.print("➕ Enter Publisher: ");
                    String publisher = sc.nextLine();

                    System.out.print("➕ Enter Quantity (in number): ");
                    int quantity = sc.nextInt();

                    System.out.print(title +','+ author+','+ genre+','+ quantity+','+ publisher);
                    System.out.print("\nYes=1 No=0 ?");
                    int answer= sc.nextInt();

                    if (answer==1){
                        data.appendToCSV(title, author, genre, quantity, publisher);
                        System.out.println("✅ Book added successfully!");
                        break;
                    }
                    else{
                        break;
                    }

                    
                case 3:
                    
                    int Addchoice;
                    do {
                        System.out.println("1️⃣  Add book to cart");
                        System.out.println("0️⃣  Exit");
                        Addchoice = sc.nextInt();
                        switch (Addchoice) {
                            case 1:
                                System.out.println("Enter Book ID (in number): ");
                                int BookID=sc.nextInt();
                                Book targetBook=existingBooks.searchBookbyID(BookID);
                                if (targetBook==null){
                                    System.out.println("No book was found !");
                                }
                                
                                else{
                                    System.out.println("Enter quantity: ");
                                    int bookQuantity=sc.nextInt();
                                    Cart.addBook(CartBookid, targetBook.title, targetBook.author, bookQuantity);
                                    System.out.println("✅ Book added to cart!");
                                    CartBookid++;
                                }
                                break;
                        
                            case 0:
                                System.out.println("Exiting cart...");
                                break;

                            default:
                                System.out.println("❌ Invalid choice!");
                                break;
                        }
                    } while (Addchoice!=0);
                    break;
                    
                    
                case 4:
                    

                    System.out.print("🛒 Enter Customer Name: ");
                    String name = sc.nextLine();

                    System.out.print("🛒 Enter Address: ");
                    String address = sc.nextLine();
                    System.out.println("✅ Order placed successfully!");
                    queueOrders.placeOrder(Orderid, name, address, Cart);
                    
                    Cart = new ListofBooks();
                    Orderid++;
                    break;

                case 5:
                    queueOrders.displayOrders();
                    break;
                case 6:
                    queueOrders.confirmOrder();
                    break;
                case 7:
                    System.out.println("Enter your book: ");
                    String pattern=sc.nextLine();
                    existingBooks.searchBookTittlebyPattern(pattern);
                    break;
                case 0:
                    System.out.println("\n👋 Exiting program...");
                    break;

                default:
                    System.out.println("❌ Invalid choice. Try again!");
            }

        } while (choice != 0);
        sc.close();
    }
}