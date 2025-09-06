// A city library needs a simple system to manage books and members.
// Requirements:
// A Library has many Books and many Members.

// Each Book has:
// title, author, isbn, isAvailable.

// A Member can borrow and return books.
// When a book is borrowed:
// Mark it as not available.

// Record the Borrow Transaction with:
// Member who borrowed
// Book borrowed
// Borrow date

// Return date (if returned).

// The system should support:
// Adding new books
// Registering new members
// Borrowing a book
// Returning a book


// Showing all current transactions

// 👉 Example Usage:
// Library: City Central Library
// Books:
// 1. The Alchemist (Available)
// 2. Clean Code (Available)

// Members:
// 1. Aniket
// 2. Ramesh

// Transaction: Aniket borrowed "The Alchemist" on 20-Aug-2025
// Transaction: Ramesh borrowed "Clean Code" on 21-Aug-2025




import java.util.*;


public class Program2 {
    
public static void main(String[] args) {
    library2 lib = new library2();
    lib.addBook("The Great Gatsby", "F. Scott Fitzgerald", "9780743273565");
    
    lib.addBook("1984", "George Orwell", "9780451524935");
    lib.registerMember("Alice");            
   
// library2.Transaction t1 = lib.new Transaction("Alice", "1984", "2025-08-20", null);

// library2.Transaction t2 = lib.new Transaction("Alice", "1984", null , "2025-08-20");

lib.borrowBook("Alice", "1984", "2025-08-20");
// lib.returnBook("Alice", "1984", "2025-08-25");


    lib.printTrasaction();
 

    

} 

} 


class library2 {
 
List<book> books = new ArrayList<>();
List<Member> members = new ArrayList<>();
List<Transaction> transactions = new ArrayList<>();



void printTrasaction(){ 
    for(Transaction t : transactions){
        System.out.println(t);

    }
}

class Transaction {
    String memberName;
    String bookTitle;
    String borrowDate;
    String returnDate;


    
    Transaction(String memberName, String bookTitle, String borrowDate, String returnDate) {
        this.memberName = memberName;
        this.bookTitle = bookTitle;
        this.borrowDate = borrowDate;
        this.returnDate = returnDate;

       
    }

    public String toString() {
    if (returnDate == "Not returned yet") {
   return "Transaction: " + memberName + " borrowed " + bookTitle + " on " + borrowDate + " and Not returned yet";
     } else {
         return "Transaction: " + memberName + " borrowed " + bookTitle + " on " + borrowDate +" and returned \"" + bookTitle + "\" on " + returnDate;
 }}

 }


void addBook(String title, String author, String isbn) {
  book b = new book(title, author, isbn, true);
  
    books.add(b);
    // Your code here
}


void registerMember(String name) {
  Member m = new Member(name);
  members.add(m);
    // Your code here

}

void borrowBook(String memberName,String bookTitle, String borrowDate) {


for(book bookElement : books){

    if(bookElement.title.equals(bookTitle) && bookElement.isAvailable){
        bookElement.isAvailable = false;

        
        Transaction t = new Transaction( memberName, bookTitle, borrowDate, "Not returned yet");
    transactions.add(t);
        return;
    }

}
 

}

void returnBook(String memberName, String bookTitle, String returnDate) {
    // Your code here
for(book bookElement : books){

    if(bookElement.title.equals(bookTitle) && !bookElement.isAvailable){
        bookElement.isAvailable = true;
  

        for(Transaction t : transactions){
            if(t.bookTitle.equals(bookTitle) && t.memberName.equals(memberName) && t.returnDate.equals("Not returned yet")){
                t.returnDate = returnDate;
            }
        }

        return;
    }
    
   
}
 
} } 


class book{ 
String title;
String author;
String isbn;
boolean isAvailable;


book(String title, String author, String isbn, boolean isAvailable){
    this.title = title;
    this.author = author;
    this.isbn = isbn;
    this.isAvailable = isAvailable;

} }

class Member{ 
String name;

Member(String name){
    this.name = name;
}

}


