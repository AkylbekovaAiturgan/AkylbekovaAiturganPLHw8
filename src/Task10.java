import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task10{
    static class Book {
        String title;
        String author;
        int year;

        Book(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        List<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            String title = scanner.next();
            String author = scanner.next();
            int year = scanner.nextInt();
            books.add(new Book(title, author, year));
        }

        for (Book book : books) {
            if (book.year > 2000) {
                System.out.println(book.title + " " + book.author + " " + book.year);
            }
        }

        scanner.close();
    }
}