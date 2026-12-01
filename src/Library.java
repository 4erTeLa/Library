import essence.Book;
import essence.Loan;
import essence.Reader;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;


public class Library {
    private HashMap<Integer,Book> books = new HashMap<>();
    private HashMap<Integer, Reader> readers = new HashMap<>();
    private HashMap<Integer, Loan> loans = new HashMap<>();
    int nextBookId=1;
    int nextReaderId=1;
    int nextLoanId=1;
    public boolean bookAdd (String title, String author, int year, String isbn){
        Book book = new Book(nextBookId,title,author,year,isbn);
        books.put(nextBookId,book);
        nextBookId++;
        return true;
    }
    public ArrayList<Book> getAllBooks (){
        ArrayList<Book> list = new ArrayList<>(books.values());
        return list;
    }
    public ArrayList<Loan> getAllLoans (){
        ArrayList<Loan> list =new ArrayList<>(loans.values());
        return list;
    }
    public int  readerAdd ( String firstName,String lastName){
        Reader reader = new Reader(nextReaderId,firstName,lastName);
        readers.put(nextBookId,reader);
        int idReader = nextReaderId;
        nextReaderId++;
        return idReader;
    }

    public boolean loanAdd (String title,int idReader){
        List<Book> bookList = getAllBooks();
        Book foundBook = null;
        for(Book book:bookList){
            if(book.getTitle().equals(title)){
                foundBook = book;
            }
        }
        int idBook = foundBook.getId();

        if (foundBook.isAvailable()){
            Loan loan = new Loan(nextLoanId,idBook,idReader, LocalDate.now());
            loans.put(nextLoanId,loan);
            nextLoanId++;
            foundBook.takeBook();
            return true;
        }else{
            return false;
        }
    }
    public boolean loanReturn(String title){
        List<Loan> loanList = getAllLoans();
        List<Book> bookList = getAllBooks();
        Book foundBook = null;
        for(Book book:bookList){
            if(book.getTitle().equals(title)){
                foundBook = book;
            }
        }
        for(Loan loan:loanList){
            if(loan.getBookId() == foundBook.getId()){
                if(loan.returnCheck()==false){
                    loan.returnMark();
                    foundBook.returnBook();
                    return true;
                }
            }
        }return false;
    }

}
