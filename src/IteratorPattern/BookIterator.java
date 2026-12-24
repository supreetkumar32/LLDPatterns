package IteratorPattern;

import java.util.NoSuchElementException;

class BookIterator implements Iterator {
    private String[] books;
    private int position = 0;

    public BookIterator(String[] books) {
        this.books = books;
    }

    @Override
    public boolean hasNext() {
        return position < books.length;
    }

    @Override
    public Object next() {
        if (hasNext()) {
            return books[position++];
        }
        throw new NoSuchElementException("No more books");
    }
}
