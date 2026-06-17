import java.util.*;
public class Member {
    private String memberId;
    private String name;
    private List<Loan> loans = new ArrayList<>();

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
    }

    public String     getMemberId() { return memberId; }
    public String     getName()     { return name; }
    public List<Loan> getLoans()    { return Collections.unmodifiableList(loans); }
    public void addLoan(Loan l)     { loans.add(l); }
    public void removeLoan(Loan l)  { loans.remove(l); }

    @Override
    public String toString() {
        return String.format("[Member: %s | %s | %d active loan(s)]",
            memberId, name, loans.size());
    }
}