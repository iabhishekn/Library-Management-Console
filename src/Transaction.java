import java.io.Serializable;
import java.time.LocalDate;

public class Transaction implements Serializable {
    private static final long serialVersionUID = 1L;
    private String txnId;
    private String userId;
    private String isbn;
    private LocalDate borrowDate;
    private LocalDate returnDate; // null if not returned
    private double finePaid;

    public Transaction(String txnId, String userId, String isbn, LocalDate borrowDate) {
        this.txnId = txnId;
        this.userId = userId;
        this.isbn = isbn;
        this.borrowDate = borrowDate;
        this.returnDate = null;
        this.finePaid = 0.0;
    }

    public String getTxnId() { return txnId; }
    public String getUserId() { return userId; }
    public String getIsbn() { return isbn; }
    public LocalDate getBorrowDate() { return borrowDate; }
    public LocalDate getReturnDate() { return returnDate; }
    public double getFinePaid() { return finePaid; }

    public void close(LocalDate returnDate, double fine) {
        this.returnDate = returnDate;
        this.finePaid = fine;
    }

    @Override
    public String toString() {
        return String.format("%s | user:%s | isbn:%s | borrow:%s | return:%s | fine:%.2f",
                txnId, userId, isbn, borrowDate.toString(),
                (returnDate == null ? "-" : returnDate.toString()), finePaid);
    }
}
