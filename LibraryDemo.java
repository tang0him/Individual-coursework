public class LibraryDemo {
    public static void main(String[] args) {
        Library lib = new Library();

        // Three books (using both constructors)
        Book b1 = new Book("978-0-06-112008-4", "To Kill a Mockingbird", "Harper Lee");
        Book b2 = new Book("978-0-7432-7356-5", "1984", "George Orwell");
        Book b3 = new Book("978-0-14-028329-7", "Of Mice and Men"); // overloaded ctor
        lib.addBook(b1); lib.addBook(b2); lib.addBook(b3);

        // Two members
        Member alice = new Member("M001", "Alice Namukasa");
        Member bob   = new Member("M002", "Bob Okello");
        lib.registerMember(alice);
        lib.registerMember(bob);

        System.out.println("=== Library State (Before) ===");
        System.out.println(lib);
        System.out.println(b1); System.out.println(b2); System.out.println(b3);

        // Lend operations
        lib.lendBook("M001", "978-0-06-112008-4");  // Alice borrows Book 1 - SUCCESS
        lib.lendBook("M002", "978-0-7432-7356-5");  // Bob borrows Book 2 - SUCCESS
        lib.lendBook("M002", "978-0-06-112008-4");  // Bob tries Book 1 - REJECTED

        System.out.println("\n=== After Lending ===");
        System.out.println(alice);
        System.out.println(bob);

        // Return Book 1
        lib.returnBook("978-0-06-112008-4");
        System.out.println("\n=== After Return ===");
        System.out.println(alice);
        System.out.println(b1);
    }
}