

public class BookProgram{
    
    String bookName, authorName, bookId;
    double price;

    BookProgram(String bookName, String authorName, String bookId, double price) {
        this.bookName = bookName;
        this.authorName = authorName;
        this.bookId = bookId;
        this.price = price;
    }

    void Display(){
        System.out.println("---------- BOOK DETAILS ----------");
        System.out.println("NAME: "+bookName);
        System.out.println("Author: "+authorName);
        System.out.println("ISBN: "+bookId);
        System.out.println("Price: "+price);
        System.out.println("----------------------------------");
        System.out.println("NAME: CHINMAY R HEGDE || USN: 1BM25CS102");
    }

    public static void main(String[] args) {
        BookProgram bp = new BookProgram("Romeo And Juliet", "Shakephere", "1BP2086", 600);
        bp.Display();
    }
}