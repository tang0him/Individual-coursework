import java.time.*;
import java.util.*;

public class Library {
    private List<Book>   books   = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book b)       { books.add(b); }
    public void registerMember(Member m) { members.add(m); }

    public void lendBook(String memberId, String isbn) {
        Book book = findBook(isbn);
        Member member = findMember(memberId);
        if (book == null)   { System.out.println("Book not found: " + isbn); return; }
        if (member == null) { System.out.println("Member not found: " + memberId); return; }

        // Business rule: at most ONE active loan per book
        if (!book.isAvailable()) {
            System.out.println("REJECTED: '" + book.getTitle() + "' is already on loan.");
            return;
        }
        LocalDate today = LocalDate.now();
        Loan loan = new Loan(member, book, today, today.plusWeeks(2));
        book.setAvailable(false);
        member.addLoan(loan);
        System.out.println("SUCCESS: " + loan);
    }

    public void returnBook(String isbn) {
        Book book = findBook(isbn);
        if (book == null) { System.out.println("Book not found: " + isbn); return; }
        if (book.isAvailable()) { System.out.println("Book was not on loan."); return; }

        for (Member m : members) {
            Loan target = null;
            for (Loan l : m.getLoans())
                if (l.getBook().getIsbn().equals(isbn)) { target = l; break; }
            if (target != null) {
                m.removeLoan(target);
                book.setAvailable(true);
                System.out.println("RETURNED: " + book.getTitle() + " by " + m.getName());
                return;
            }
        }
    }

    public Book searchByTitle(String title) {
        for (Book b : books)
            if (b.getTitle().equalsIgnoreCase(title)) return b;
        return null;
    }

    private Book   findBook(String isbn) {
        for (Book b : books) if (b.getIsbn().equals(isbn)) return b; return null; }
    private Member findMember(String id) {
        for (Member m : members) if (m.getMemberId().equals(id)) return m; return null; }

    @Override public String toString() {
        return String.format("[Library: %d book(s), %d member(s)]", books.size(), members.size()); }
}