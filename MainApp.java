public class MainApp {

    public static void main(String[] args) {
        Book book1 = new Book("Clean Code", "Robert C. Martin", 3200.0, 2008, 464);

        // B. Create book2 via the DEFAULT constructor + setters
        Book book2 = new Book();
        book2.setTitle("Effective Java");
        book2.setAuthor("Joshua Bloch");
        book2.setPrice(4500.0);
        book2.setYear(2018);

        // C. Display both
        System.out.println("=== Book 1 ===");
        book1.displayInfo();
        System.out.println("=== Book 2 ===");
        book2.displayInfo();

        // D. Test VALIDATION -- these should be REJECTED
        System.out.println("\n--- Testing validation ---");
        book1.setPrice(-500.0);
        book1.setYear(1200);
        book1.setTitle("");
        book1.setAuthor(null);
        book1.setPages(-5);

        // E. Valid changes should be accepted
        book1.setPrice(2900.0);
        book1.setPages(500);
        System.out.println("\n=== Book 1 after valid updates ===");
        book1.displayInfo();

        // F. isRecent() behavior
        System.out.println("Is Book 1 recent? " + book1.isRecent());
        System.out.println("Is Book 2 recent? " + book2.isRecent());

        // G. Copy constructor
        Book book3 = new Book(book1);
        book3.setTitle("Clean Code (2nd Edition)");
        System.out.println("\n=== Book 3 (copy of Book 1) ===");
        book3.displayInfo();

        // H. Static counter
        System.out.println("Total books created: " + Book.getBookCount());

        // Task 02 
        Book book4 = new Book("rich dad poor dad", "robort kyosaki", 1200.0, 1999, 240);
        book4.displayInfo();
        // Task 3

System.out.println("\n=== Task 3 ===");

book4.setPages(0);
book4.displayInfo();

book4.setPages(-10);
book4.displayInfo();

book4.setYear(2050);
book4.displayInfo();

// task03
book4.setPages(350);
book4.setYear(2020);
book4.displayInfo();
// Task 4
System.out.println("Book 1 is long ? " + book1.islong());
System.out.println("Book 2 is long ? " + book2.islong());
System.out.println("Book 3 is long ? " + book3.islong());
System.out.println("Book 4 is long ? " + book4.islong());
    }
}