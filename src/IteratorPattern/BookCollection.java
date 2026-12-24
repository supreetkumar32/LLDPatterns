package IteratorPattern;

class BookCollection implements Aggregate {
    private String[] books = {
        "Java",
        "Python",
        "Spring Boot"
    };

    @Override
    public Iterator createIterator() {
        return new BookIterator(books);
    }
}
