package librarymanagementsystem;

class Book {
    // field
    String title;
    String author;
    int bookId;
    boolean isAvailable;

    // class method for property (Getter/Setter)
    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public void setBookId(int bookId) {
        this.bookId = bookId;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean isAvailable) {
        this.isAvailable = isAvailable;
    }

    // class constructor i.e. parameterized
    public Book(String title, String author, int bookId, boolean isAvailable) {
        // referencing for caller
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.isAvailable = isAvailable;
    }

    // class method for computation / display
    public String dispBookInfo() {
        return ("Book Title: " + this.title +
                ", Author: " + this.author +
                ", Book ID: " + this.bookId +
                ", Available: " + this.isAvailable + ".");
    }
}
