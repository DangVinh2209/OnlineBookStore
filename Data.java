import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class Data {
    String filePath = "Draft.csv";

    ListofBooks loadFromCSV() {
        ListofBooks existingBooks = new ListofBooks();
        int id=0;
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            boolean isFirstLine = true; 
            
            while ((line = br.readLine()) != null) {
                if (isFirstLine) {
                    isFirstLine = false; 
                    continue; 
                }
                id=id+1;
                String title = line.split(",")[0];
                String author = line.split(",")[1];
                int quantity = Integer.parseInt(line.split(",")[3]);
                existingBooks.addBook(id,title, author, quantity);
                
            }

        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
        return existingBooks;
    }

    void appendToCSV(String title, String author,String genre, int quantity, String publisher) {

        try (FileWriter fw = new FileWriter(filePath, true)) { // true = append mode
            // Format must match your CSV structure
            // Assuming: title,author,?,quantity
            fw.append("\n")
              .append(title)
              .append(",")
              .append(author)
              .append(",")
              .append(genre)
              .append(",")
              .append(String.valueOf(quantity))
              .append(",")
              .append(publisher);

        } catch (IOException e) {
            System.out.println("Error writing file: " + e.getMessage());
        }
    }
}