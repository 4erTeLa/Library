package essence;

import java.time.LocalDate;

public class Loan {
    int id;
    int bookId;
    int readerId;
    LocalDate issueDate;
    LocalDate returnDate;

    public int getId() {
        return id;
    }

    public int getBookId() {
        return bookId;
    }

    public int getReaderId() {
        return readerId;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public Loan(int id, int bookId, int readerId, LocalDate issueDate) {
        this.id = id;
        this.bookId = bookId;
        this.readerId = readerId;
        this.issueDate = issueDate;
    }

    public void returnMark (){
      returnDate = LocalDate.now();
    }

    public boolean returnCheck (){
        if (returnDate == null){
            return false;
        }else{
            return true;
        }
    }
}
