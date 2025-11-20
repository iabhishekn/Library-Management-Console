import java.io.Serializable;

public class Book implements Serializable {
    private static final long serialVersionUID = 1L;
    private String isbn;
    private String title;
    private String author;
    private String section;
    private int totalCopies;
    private int availableCopies;
    private int borrowCount; // how many times this book was borrowed

    public Book(String isbn, String title, String author, String section, int copies) {
        this.isbn = isbn.trim();
        this.title = title.trim();
        this.author = author.trim();
        this.section = section.trim();
        this.totalCopies = copies;
        this.availableCopies = copies;
        this.borrowCount = 0;
    }

    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getSection() { return section; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }
    public int getBorrowCount() { return borrowCount; }

    public void setAvailableCopies(int v) { availableCopies = v; }
    public void increaseCopies(int n) { totalCopies += n; availableCopies += n; }
    public boolean borrowOne() {
        if (availableCopies <= 0) return false;
        availableCopies--;
        borrowCount++;
        return true;
    }
    public void returnOne() { availableCopies++; }

    @Override
    public String toString() {
        return String.format("%s | %s | %s | %s | total:%d avail:%d borrows:%d",
                isbn, title, author, section, totalCopies, availableCopies, borrowCount);
    }
}