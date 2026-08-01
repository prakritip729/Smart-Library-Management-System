package librarymanagement;

import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<Student> students = new ArrayList<>();
    private FileManager fileManager = new FileManager();

    public Library() {
        books = fileManager.loadBooks();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        fileManager.saveBooks(books);
        System.out.println("Book added successfully.");
    }

    // Display Books
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBook();
        }
    }

    // Search Book by ID
    public Book searchBook(int id) {

        for (Book book : books) {

            if (book.getBookId() == id) {
                return book;
            }

        }

        return null;
    }
        // Issue Book
    public void issueBook(int id) {

        Book book = searchBook(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (book.isAvailable()) {
            book.setAvailable(false);
            fileManager.saveBooks(books);
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book is already issued.");
        }
    }

    // Return Book
    public void returnBook(int id) {

        Book book = searchBook(id);

        if (book == null) {
            System.out.println("Book not found.");
            return;
        }

        if (!book.isAvailable()) {
            book.setAvailable(true);
            fileManager.saveBooks(books);
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Book is already available.");
        }
    }

    // Add Student
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    // Display Students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student student : students) {
            student.displayStudent();
        }
    }
        // Search Book by Name
    public Book searchBookByName(String name) {

        for (Book book : books) {

            if (book.getBookName().equalsIgnoreCase(name)) {
                return book;
            }

        }

        return null;
    }

    // Update Book
    public void updateBook(int id, String name, String author, String category) {

        for (Book book : books) {

            if (book.getBookId() == id) {

                book.setBookName(name);
                book.setAuthor(author);
                book.setCategory(category);

                fileManager.saveBooks(books);

                System.out.println("Book updated successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Delete Book
    public void deleteBook(int id) {

        for (int i = 0; i < books.size(); i++) {

            if (books.get(i).getBookId() == id) {

                books.remove(i);

                fileManager.saveBooks(books);

                System.out.println("Book deleted successfully.");
                return;
            }
        }

        System.out.println("Book not found.");
    }

    // Library Statistics
    public void displayStatistics() {

        int totalBooks = books.size();
        int issuedBooks = 0;

        for (Book book : books) {
            if (!book.isAvailable()) {
                issuedBooks++;
            }
        }

        int availableBooks = totalBooks - issuedBooks;
        int totalStudents = students.size();

        System.out.println("\n========= Library Statistics =========");
        System.out.println("Total Books     : " + totalBooks);
        System.out.println("Available Books : " + availableBooks);
        System.out.println("Issued Books    : " + issuedBooks);
        System.out.println("Total Students  : " + totalStudents);
        System.out.println("======================================");
    }
}