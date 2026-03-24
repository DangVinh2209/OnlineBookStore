public class QueueOrders {
    Order front;
    Order rear;

    void placeOrder(int id, String name, String address, ListofBooks bookQueue) {
        Order newOrder = new Order(id, name, address, bookQueue);
        if (front == null) {
            front = newOrder;
            rear = newOrder;
            return;
        } 
        rear.next = newOrder;
        rear = newOrder;
    }
    void confirmOrder() {
        if (front == null) {
            System.out.println("No orders to confirm.");
            return;
        }
        System.out.println("Order of " + front.customerName+" is processed");
        front = front.next;
        if (front == null) {
            rear = null;
        }
    }
    Order SearchbyID(Order front, Order rear, int id) {
        if (front == null )
            return null;

        Order middle = getMiddleOrder(front, rear);

        if (middle.orderID == id)
            return middle;
        if (middle.orderID > id)
            return SearchbyID(front, middle, id);

        else
            return SearchbyID(middle.next, rear, id);
    }
    void SearchbyName(Order front, String typedname){
        if (front==null){
            System.out.println("There's no order in queue");
        }
        else{
            Naivesearch searcher=new Naivesearch();
            boolean found=false;
            while(front != null){
                if(searcher.naiveSearch(front.customerName, typedname)){
                    displaySearchedOrder(front);
                    found=true;
                }
                front=front.next;
            }
            if(!found){
                System.out.println("There's no order with name: "+typedname);
            }
        }
    }

    // books need to be sorted by title first
    // void SearchbyTitle(Order front, String searchedString) {
    //     Order current = front;
    //     if (current == null) {
    //         System.out.println("Book not found.");
    //         return;
    //     }
    //     while (current != null) {
    //         while (current.Books.head != null) {
    //             if (current.Books.head.title.contains(searchedString)) {
    //                 displaySearchedOrder(current);
    //                 break;
    //             }
    //             current.Books.head = current.Books.head.next;
    //         }
    //         current = current.next;
    //     }

    // }
    // void SearchbyAuthor(Order front, String searchedString) {
    //     Order current = front;
    //     if (current == null) {
    //         System.out.println("Book not found.");
    //         return;
    //     }
    //     while (current != null) {
    //         while (current.Books.head != null) {
    //             if (current.Books.head.author.contains(searchedString)) {
    //                 displaySearchedOrder(current);
    //                 break;
    //             }
    //             current.Books.head = current.Books.head.next;
    //         }
    //         current = current.next;
    //     }

    // }
    Order getMiddleOrder(Order front, Order rear) {
        if (front == null) return null;
        Order slow = front;
        Order fast = front;
        while (fast != rear && fast.next != rear) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    void displayOrders() {
        Order current = front;
        while (current != null) {
            System.out.println("Order ID: " + current.orderID + ", Customer Name: " + current.customerName + ", Address: " + current.address);
            System.out.println("Books in the order:");
            current.Books.displayBooks();
            System.out.println('\n');
            current = current.next;
        }
    }
    void displaySearchedOrder(Order order) {
        if (order != null) {
            System.out.println("Order ID: " + order.orderID + ", Customer Name: " + order.customerName + ", Address: " + order.address);
            System.out.println("Books in the order:");
            order.Books.displayBooks();
        } else {
            System.out.println("Order not found.");
        }
    }
    int compareStrings(String a, String b) {
        int i = 0;
        while (i < a.length() && i < b.length()) {

            if (a.toCharArray()[i] != b.toCharArray()[i]) {
                return a.toCharArray()[i] - b.toCharArray()[i];
            }

            i++;
        }
        return a.length() - b.length();
    }

}
