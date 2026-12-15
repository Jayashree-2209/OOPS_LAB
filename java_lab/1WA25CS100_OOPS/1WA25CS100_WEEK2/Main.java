class Book {
    int bookId;
    String title;
    String author;
    int price;

    private static int totalBooksCreated = 0;

  
    public Book(int bookId, String title, String author, int price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        
       
        totalBooksCreated++;
    }


    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

 
    public static int getTotalBooksCreated() {
        return totalBooksCreated;
    }

    public void displayBookInfo() {
        System.out.println("Book ID: " + bookId + " | Title: \"" + title + "\" | Author: " + author + " | Price: $" + price);
    }

    public boolean search(int searchId) {
        return this.bookId == searchId;
    }

    public boolean Search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle);
    }
    public Book getCostlierBook(Book otherBook) {
        if (this.price >= otherBook.price) {
            return this;
        } else {
            return otherBook;
        }
    }
}
public class Main {
    public static void main(String[] args) {
        
        Book book1 = new Book(101, "Java Programming", "James Gosling", 490);
        Book book2 = new Book(102, "Clean Code", "Robert C. Martin", 398);
        Book book3 = new Book(103, "Effective Java", "Joshua Bloch", 550);

        System.out.println("--- Total Books Created ---");
        System.out.println("Total books in system: " + Book.getTotalBooksCreated() + "\n");

        System.out.println("--- Displaying Book Information ---");
        book1.displayBookInfo();
        book2.displayBookInfo();
        book3.displayBookInfo();
        System.out.println();

        System.out.println("--- Demonstrating Search Functionality ---");
        
        int searchId = 102;
        System.out.print("Searching for Book ID " + searchId + ": ");
        if (book2.search(searchId)) {
            System.out.println("Found! Details below:");
            book2.displayBookInfo();
        } else {
            System.out.println("Not found.");
        }

        String searchTitle = "Effective Java";
        System.out.print("Searching for Title \"" + searchTitle + "\": ");
        if (book3.Search(searchTitle)) {
            System.out.println("Found! Details below:");
            book3.displayBookInfo();
        } else {
            System.out.println("Not found.");
        }
        System.out.println();

        System.out.println("--- Finding the Costlier Book ---");
        System.out.println("Comparing \"" + book1.getTitle() + "\" vs \"" + book3.getTitle() + "\"");
        Book expensive = book1.getCostlierBook(book3);
        System.out.print("The costlier book is: ");
        expensive.displayBookInfo();
    }
}
