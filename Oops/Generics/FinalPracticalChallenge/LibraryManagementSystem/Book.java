package Oops.Generics.FinalPracticalChallenge.LibraryManagementSystem;

public class Book {
    private int bookId;
    private String title;
    private double price;

   public Book(int bookId,String title,double price){
        this.bookId=bookId;
        this.title=title;
        this.price=price;
    }

    public double getPrice() {
        return price;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "bookId=" + bookId +
                ", title='" + title + '\'' +
                ", price=" + price +
                '}';
    }
}
