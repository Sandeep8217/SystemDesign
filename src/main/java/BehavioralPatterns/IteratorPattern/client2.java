package BehavioralPatterns.IteratorPattern;

import java.util.Iterator;

public class client2 {
    public static void main(String[] args) {
        BookCollectionV2 bookCollectionV2 = new BookCollectionV2();
        bookCollectionV2.addBook(new Book("Java Book"));
        bookCollectionV2.addBook(new Book("C++ Book"));
        bookCollectionV2.addBook(new Book("Python Book"));

        for (Book book : bookCollectionV2) {
            System.out.println(book);
        }
    }
}
