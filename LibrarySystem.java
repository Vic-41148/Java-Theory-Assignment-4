// # Name: Aditya Shibu
// # Roll Number: 2401201047
// # Class & Section: SEC B
// # Course: BCA AI&DS
import java.io.*;
import java.util.*;

public class LibrarySystem {

    static class Book implements Comparable<Book> {

        private int bookId;
        private String title;
        private String author;
        private String category;
        private boolean isIssued;

        public Book(int bookId, String title, String author, String category) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.category = category;
            this.isIssued = false;
        }

        public int getBookId() {
            return bookId;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public String getCategory() {
            return category;
        }

        public boolean isIssued() {
            return isIssued;
        }

        public void markAsIssued() {
            isIssued = true;
        }

        public void markAsReturned() {
            isIssued = false;
        }

        public void displayBookDetails() {
            System.out.println("Book ID: " + bookId);
            System.out.println("Title: " + title);
            System.out.println("Author: " + author);
            System.out.println("Category: " + category);
            System.out.println("Issued: " + (isIssued ? "Yes" : "No"));
        }

        @Override
        public int compareTo(Book other) {
            return this.title.compareToIgnoreCase(other.title);
        }

        @Override
        public String toString() {
            return bookId + "," + title + "," + author + "," + category + "," + isIssued;
        }

        public static Book fromString(String line) {
            String[] p = line.split(",");
            if (p.length == 5) {
                Book b = new Book(Integer.parseInt(p[0]), p[1], p[2], p[3]);
                b.isIssued = Boolean.parseBoolean(p[4]);
                return b;
            }
            return null;
        }
    }

    static class Member {

        private int memberId;
        private String name;
        private String email;
        private List<Integer> issuedBooks = new ArrayList<>();

        public Member(int memberId, String name, String email) {
            this.memberId = memberId;
            this.name = name;
            this.email = email;
        }

        public int getMemberId() {
            return memberId;
        }

        public String getName() {
            return name;
        }

        public String getEmail() {
            return email;
        }

        public void addIssuedBook(int bookId) {
            issuedBooks.add(bookId);
        }

        public void returnIssuedBook(int bookId) {
            issuedBooks.remove(Integer.valueOf(bookId));
        }

        public void displayMemberDetails() {
            System.out.println("Member ID: " + memberId);
            System.out.println("Name: " + name);
            System.out.println("Email: " + email);
            System.out.println("Issued Books: " + issuedBooks);
        }

        @Override
        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append(memberId).append(",").append(name).append(",").append(email).append(",");
            for (int i = 0; i < issuedBooks.size(); i++) {
                sb.append(issuedBooks.get(i));
                if (i < issuedBooks.size() - 1) {
                    sb.append(";");
                }
            }
            return sb.toString();
        }

        public static Member fromString(String line) {
            String[] p = line.split(",", 4);
            if (p.length >= 3) {
                Member m = new Member(Integer.parseInt(p[0]), p[1], p[2]);
                if (p.length == 4 && !p[3].isEmpty()) {
                    String[] books = p[3].split(";");
                    for (String b : books) {
                        m.issuedBooks.add(Integer.parseInt(b));
                    }
                }
                return m;
            }
            return null;
        }
    }

    static class LibraryManager {

        private Map<Integer, Book> books = new HashMap<>();
        private Map<Integer, Member> members = new HashMap<>();
        private final String BOOK_FILE = "books.txt";
        private final String MEMBER_FILE = "members.txt";
        private Scanner sc = new Scanner(System.in);

        public LibraryManager() {
            loadFromFile();
        }

        private void saveBooks() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOK_FILE))) {
                for (Book b : books.values()) {
                    bw.write(b.toString());
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error saving books: " + e.getMessage());
            }
        }

        private void saveMembers() {
            try (BufferedWriter bw = new BufferedWriter(new FileWriter(MEMBER_FILE))) {
                for (Member m : members.values()) {
                    bw.write(m.toString());
                    bw.newLine();
                }
            } catch (IOException e) {
                System.out.println("Error saving members: " + e.getMessage());
            }
        }

        private void saveToFile() {
            saveBooks();
            saveMembers();
        }

        private void loadFromFile() {
            try (BufferedReader br = new BufferedReader(new FileReader(BOOK_FILE))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Book b = Book.fromString(line);
                    if (b != null) {
                        books.put(b.getBookId(), b);
                    }
                }
            } catch (IOException e) {
            }

            try (BufferedReader br = new BufferedReader(new FileReader(MEMBER_FILE))) {
                String line;
                while ((line = br.readLine()) != null) {
                    Member m = Member.fromString(line);
                    if (m != null) {
                        members.put(m.getMemberId(), m);
                    }
                }
            } catch (IOException e) {
            }
        }

        public void addBook() {
            try {
                System.out.print("Enter Book ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                if (books.containsKey(id)) {
                    System.out.println("Book ID already exists.");
                    return;
                }
                System.out.print("Enter Title: ");
                String title = sc.nextLine();
                System.out.print("Enter Author: ");
                String author = sc.nextLine();
                System.out.print("Enter Category: ");
                String category = sc.nextLine();

                Book b = new Book(id, title, author, category);
                books.put(id, b);
                saveBooks();
                System.out.println("Book added successfully!");
            } catch (Exception e) {
                System.out.println("Error adding book: " + e.getMessage());
            }
        }

        public void addMember() {
            try {
                System.out.print("Enter Member ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                if (members.containsKey(id)) {
                    System.out.println("Member ID already exists.");
                    return;
                }
                System.out.print("Enter Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Email: ");
                String email = sc.nextLine();

                Member m = new Member(id, name, email);
                members.put(id, m);
                saveMembers();
                System.out.println("Member added successfully!");
            } catch (Exception e) {
                System.out.println("Error adding member: " + e.getMessage());
            }
        }

        public void issueBook() {
            try {
                System.out.print("Enter Member ID: ");
                int mid = sc.nextInt();
                System.out.print("Enter Book ID: ");
                int bid = sc.nextInt();

                Book b = books.get(bid);
                Member m = members.get(mid);

                if (b == null) {
                    System.out.println("Book not found.");
                    return;
                }
                if (m == null) {
                    System.out.println("Member not found.");
                    return;
                }
                if (b.isIssued()) {
                    System.out.println("Book already issued.");
                    return;
                }

                b.markAsIssued();
                m.addIssuedBook(bid);
                saveToFile();
                System.out.println("Book issued successfully!");
            } catch (Exception e) {
                System.out.println("Error issuing book: " + e.getMessage());
            }
        }

        public void returnBook() {
            try {
                System.out.print("Enter Member ID: ");
                int mid = sc.nextInt();
                System.out.print("Enter Book ID: ");
                int bid = sc.nextInt();

                Book b = books.get(bid);
                Member m = members.get(mid);

                if (b == null || m == null) {
                    System.out.println("Invalid IDs.");
                    return;
                }
                if (!b.isIssued()) {
                    System.out.println("Book was not issued.");
                    return;
                }

                b.markAsReturned();
                m.returnIssuedBook(bid);
                saveToFile();
                System.out.println("Book returned successfully!");
            } catch (Exception e) {
                System.out.println("Error returning book: " + e.getMessage());
            }
        }

        public void searchBooks() {
            sc.nextLine();
            System.out.print("Enter keyword (title/author/category): ");
            String key = sc.nextLine().toLowerCase();
            for (Book b : books.values()) {
                if (b.getTitle().toLowerCase().contains(key)
                        || b.getAuthor().toLowerCase().contains(key)
                        || b.getCategory().toLowerCase().contains(key)) {
                    b.displayBookDetails();
                    System.out.println("----------------------");
                }
            }
        }

        public void sortBooks() {
            System.out.println("1. Sort by Title\n2. Sort by Author");
            int ch = sc.nextInt();
            List<Book> list = new ArrayList<>(books.values());
            if (ch == 1) {
                Collections.sort(list);
            } else {
                list.sort(Comparator.comparing(Book::getAuthor));
            }
            for (Book b : list) {
                b.displayBookDetails();
                System.out.println("----------------------");
            }
        }

        public void menu() {
            while (true) {
                System.out.println("\n===== City Library Digital Management System =====");
                System.out.println("1. Add Book");
                System.out.println("2. Add Member");
                System.out.println("3. Issue Book");
                System.out.println("4. Return Book");
                System.out.println("5. Search Books");
                System.out.println("6. Sort Books");
                System.out.println("7. Exit");
                System.out.print("Enter choice: ");

                int ch = sc.nextInt();
                switch (ch) {
                    case 1 ->
                        addBook();
                    case 2 ->
                        addMember();
                    case 3 ->
                        issueBook();
                    case 4 ->
                        returnBook();
                    case 5 ->
                        searchBooks();
                    case 6 ->
                        sortBooks();
                    case 7 -> {
                        saveToFile();
                        System.out.println("Exiting program. Data saved.");
                        return;
                    }
                    default ->
                        System.out.println("Invalid choice!");
                }
            }
        }
    }

    public static void main(String[] args) {
        LibraryManager manager = new LibraryManager();
        manager.menu();
    }
}