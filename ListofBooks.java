public class ListofBooks {
    Book head;
    void addBook(int id,String title, String author, int quantity) {
        Book newBook = new Book(id,title, author, quantity);
        if (head == null) {
            head = newBook;
            return;
        } 
        Book current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newBook;
    }
    void displayBooks() {
        Book current = head;
        while (current != null) {
            System.out.println(current.bookID+") Title: " + current.title + "\nAuthor: " + current.author + "\nQuantity: " + current.quantity+ "\n");
            current = current.next;
        }
    }
    int total=0;
    int totalBooks(){
        Book current = head;
        while(current!=null){
            total+=1;
            current=current.next;
        }
        return total;
    }
    Book getMiddleBook(Book firstBook){
        if (firstBook == null) return firstBook;

        Book slow = firstBook;
        Book fast = firstBook.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        return slow;
    }
    Book SortedMerge(Book a, Book b,int type) {
        if (a == null) return b;
        if (b == null) return a;

        Book result;
        switch (type) {
            case 0: //type = 0 is sorted by title
                if (a.title.compareTo(b.title) <= 0) {
                    result = a;
                    result.next = SortedMerge(a.next, b,type);
                } else {
                    result = b;
                    result.next = SortedMerge(a, b.next,type);
                }
                break;
            case 1: //type = 1 is sorted by author
                if (a.author.compareTo(b.author) <= 0) {
                    result = a;
                    result.next = SortedMerge(a.next, b,type);
                } else {
                    result = b;
                    result.next = SortedMerge(a, b.next,type);
                }
                break;
            default:
                return null;
        }
        return result;
    }
    Book sortBooksbyTitle(Book book ){
        if (book == null || book.next == null) {
            return book;
        }
        Book middle = getMiddleBook(book);
        Book nextOfMiddle = middle.next;
        middle.next = null;
        Book left = sortBooksbyTitle(book);
        Book right = sortBooksbyTitle(nextOfMiddle);
        return SortedMerge(left, right,0);//0 is sorted by tittle
    }
    Book sortBooksbyAuthor(Book book ){
        if (book == null || book.next == null) {
            return book;
        }
        Book middle = getMiddleBook(book);
        Book nextOfMiddle = middle.next;
        middle.next = null;
        Book left = sortBooksbyAuthor(book);
        Book right = sortBooksbyAuthor(nextOfMiddle);
        return SortedMerge(left, right,1);//1 is sorted by author
    }
    Book searchBookbyID(int ID){
        Book temp = head; // use a temporary pointer

        while (temp != null) {
            if (temp.bookID == ID) {
                return temp; // found
            }
            temp = temp.next;
        }

        return null; // not found
    }
    void searchBookTittlebyPattern(String pattern){
        Book current=head;
        while (current!=null){
            boolean targetBook=new Naivesearch().naiveSearch(current.title, pattern);
            if(targetBook){
                System.out.println(current.bookID+") Title: " + current.title + "\nAuthor: " + current.author + "\nQuantity: " + current.quantity+ "\n");
            }
            current=current.next;
        }
    }
}
