import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
        FileManager.saveBooks(books);
        System.out.println("Book Added Successfully.");
    }

    public void viewBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available.");
            return;
        }

        for (Book book : books) {
            System.out.println("ID: " + book.getId()
                    + " Title: " + book.getTitle()
                    + " Author: " + book.getAuthor());
        }
    }

    public void searchBook(int id) {

        for (Book book : books) {
            if (book.getId() == id) {
                System.out.println("Book Found:");
                System.out.println(book.getTitle() + " by "
                        + book.getAuthor());
                return;
            }
        }

        System.out.println("Book Not Found.");
    }

    public void deleteBook(int id) {

        boolean removed = books.removeIf(book -> book.getId() == id);

        if (removed) {
            FileManager.saveBooks(books);
            System.out.println("Book Deleted.");
        } else {
            System.out.println("Book Not Found.");
        }
    }
}