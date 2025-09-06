// Create a class Library that has a nested (inner) class Book.

// Book should store title and author.

// Library should have a method addBook(title, author) that creates a Book object and stores it in a list.

// Write a method showBooks() that prints all the books in the library.


import java.util.*;

public class Program1{
  


  public static void main(String[] args) {

    Library library = new Library();
    library.addBook("1984", "George Orwell");
    library.addBook("To Kill a Mockingbird", "Harper Lee");

    library.showBooks();

    }


}

      class Library {
        private List<Book> books = new ArrayList<>();

        public void addBook(String title, String author) {
            books.add(new Book(title, author));
        }

        public void showBooks() {
            for (Book book : books) {
                System.out.println("Title: " + book.title + ", Author: " + book.author);
            }
        }

        class Book {
            String title;
            String author;

            Book(String title, String author) {
                this.title = title;
                this.author = author;
            }
        }

}