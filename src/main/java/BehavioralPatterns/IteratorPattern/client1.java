package BehavioralPatterns.IteratorPattern;

import java.util.*;

class Book implements Comparable<Book>{
    private final String title;

    public Book(String title){
        this.title = title;
    }

    public String getTitle(){
        return title;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                '}';
    }
    @Override
    public int compareTo(Book o) {
        return this.title.compareTo(o.title);
    }
}
class BookIterator implements Iterator<Book> {

    private final List<Book> books ;
    private int position = 0;

    public BookIterator(List<Book>books){
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return position < books.size();
    }

    @Override
    public Book next() {
        return books.get(position++);
    }
}
class BookCollectionV1{
    private List<Book>books = new ArrayList<>();

    public void addBook(Book book){
        books.add(book);
    }

    public List<Book> getBooks() {
        return books;
    }
    public Iterator<Book> createIterator(){
        return new BookIterator(this.books);
    }
}

class BookCollectionV2 implements Iterable<Book>{
    private TreeSet<Book> books = new TreeSet<>();

    public void addBook(Book book){
        books.add(book);
    }
    @Override
    public java.util.Iterator<Book> iterator(){
        return books.iterator();
    }
}
public class client1{
    public static void main(String[] args) {
        BookCollectionV1 bookCollectionV1 = new BookCollectionV1();
        bookCollectionV1.addBook(new Book("Java Book"));
        bookCollectionV1.addBook(new Book("C++ Book"));
        bookCollectionV1.addBook(new Book("Python Book"));

        Iterator<Book>bookIterator = bookCollectionV1.createIterator();
        while (bookIterator.hasNext()) {
            Book book = bookIterator.next();
            System.out.println(book);
        }
    }
}

