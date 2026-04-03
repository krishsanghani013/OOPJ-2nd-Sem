/*Declare a class called book having author_name as private data member. Extend book
class to have two sub classes called book_publication & paper_publication. Each of
these classes have private member called title. Write a complete program to show
usage of dynamic method dispatch (dynamic polymorphism) to display book or paper
publications of given author. */

abstract class Book {
    private String authorName;

    public Book(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorName() {
        return authorName;
    }

    public abstract void displayPublication();
}

class BookPublication extends Book {
    private String title;

    public BookPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    @Override
    public void displayPublication() {
        System.out.println("Book publication: " + title + " by " + getAuthorName());
    }
}

class PaperPublication extends Book {
    private String title;

    public PaperPublication(String authorName, String title) {
        super(authorName);
        this.title = title;
    }

    @Override
    public void displayPublication() {
        System.out.println("Paper publication: " + title + " by " + getAuthorName());
    }
}

public class DynamicPublication {

    public static void main(String[] args) {
        java.util.Scanner sc = new java.util.Scanner(System.in);
        Book book1 = new BookPublication("Author A", "Book Title A");
        Book book2 = new BookPublication("Author B", "Book Title B");

        System.out.println("Book Publications:");
        
        book1.displayPublication();
        book2.displayPublication();

        System.out.println("Enter Case 1 for Book Publication and Case 2 for Paper Publication:");

        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            System.out.println("Enter author name:");
            String authorName = sc.nextLine();

            System.out.println("Enter book title:");
            String title = sc.nextLine();

            Book book = new BookPublication(authorName, title);
            book.displayPublication();

        } else if (choice == 2) {
            System.out.println("Enter author name:");
            String authorName = sc.nextLine();

            System.out.println("Enter paper title:");
            String title = sc.nextLine();

            Book paper = new PaperPublication(authorName, title);
            paper.displayPublication();

        } else {
            System.out.println("Invalid choice!!!!!!!!!!!!!!!!!");
        }
    }

}
