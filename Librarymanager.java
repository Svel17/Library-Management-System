import java.sql.*;
import java.util.Scanner;

public class Librarymanager {

    static void addBook(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Book Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Author Name: ");
            String author = sc.nextLine();
           
            System.out.print("Enter Price: ");
            int price = sc.nextInt();

            String query = "INSERT INTO books(book_id, book_name, author_name,price) VALUES (?, ?, ?,?)";

            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, author);
            ps.setInt(4, price);

            ps.executeUpdate();

            System.out.println("Book Added");

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    static void viewBooks(Connection con) {

        try {

            String query = "SELECT * FROM books";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while(rs.next()) {

                System.out.println(
                    rs.getInt("book_id") + " " +
                    rs.getString("book_name") + " " +
                    rs.getString("author_name")+ " " +
                    rs.getInt("price")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    static void deleteBook(Connection con, Scanner sc) {

        try {

            System.out.print("Enter Book ID: ");
            int id = sc.nextInt();

            String query ="DELETE FROM books WHERE book_id=?";
            PreparedStatement ps = con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Book Deleted");
            }
            else {
                System.out.println("Book Not Found");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    public static void main(String[] args) {

    try {

        Class.forName("com.mysql.cj.jdbc.Driver");

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/librarydb",
            "root",
            "svel@root123"
        );

        System.out.println("Connected to database");

        Scanner sc = new Scanner(System.in);

        int choice;

        do {

            System.out.println("\n1. Add Book");
            System.out.println("2. View All Books");
            System.out.println("3. Delete Book");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch(choice) {

                case 1:
                    addBook(con, sc);
                    break;

                case 2:
                    viewBooks(con);
                    break;

                case 3:
                    deleteBook(con, sc);
                    break;

                case 4:
                    System.out.println("Goodbye!");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);

        con.close();
        sc.close();

    } catch(Exception e) {

        System.out.println(e);
    }
}}