package librarymanagement;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n========== SMART LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Display Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Name");
            System.out.println("5. Update Book");
            System.out.println("6. Delete Book");
            System.out.println("7. Issue Book");
            System.out.println("8. Return Book");
            System.out.println("9. Add Student");
            System.out.println("10. Display Students");
            System.out.println("11. Library Statistics");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Book Name: ");
                    String name = sc.nextLine();

                    System.out.print("Author: ");
                    String author = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    library.addBook(new Book(id, name, author, category));

                    break;

                case 2:

                    library.displayBooks();

                    break;

                case 3:

                    System.out.print("Enter Book ID: ");
                    int searchId = sc.nextInt();

                    Book book = library.searchBook(searchId);

                    if (book != null)
                        book.displayBook();
                    else
                        System.out.println("Book not found.");

                    break;

                case 4:

                    sc.nextLine();

                    System.out.print("Enter Book Name: ");
                    String searchName = sc.nextLine();

                    Book searchedBook = library.searchBookByName(searchName);

                    if (searchedBook != null)
                        searchedBook.displayBook();
                    else
                        System.out.println("Book not found.");

                    break;
                                    case 5:

                    System.out.print("Book ID: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();

                    System.out.print("New Book Name: ");
                    String newName = sc.nextLine();

                    System.out.print("New Author: ");
                    String newAuthor = sc.nextLine();

                    System.out.print("New Category: ");
                    String newCategory = sc.nextLine();

                    library.updateBook(updateId, newName, newAuthor, newCategory);

                    break;

                case 6:

                    System.out.print("Enter Book ID: ");
                    int deleteId = sc.nextInt();

                    library.deleteBook(deleteId);

                    break;

                case 7:

                    System.out.print("Enter Book ID: ");
                    library.issueBook(sc.nextInt());

                    break;

                case 8:

                    System.out.print("Enter Book ID: ");
                    library.returnBook(sc.nextInt());

                    break;

                case 9:

                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Student Name: ");
                    String sname = sc.nextLine();

                    System.out.print("Branch: ");
                    String branch = sc.nextLine();

                    System.out.print("Year: ");
                    String year = sc.nextLine();

                    library.addStudent(new Student(sid, sname, branch, year));

                    break;

                case 10:

                    library.displayStudents();

                    break;

                case 11:

                    library.displayStatistics();

                    break;

                case 12:

                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:

                    System.out.println("Invalid Choice!");
            }
        }
    }
}