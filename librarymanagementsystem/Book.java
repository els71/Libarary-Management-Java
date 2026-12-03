package librarymanagementsystem;


class Book {
    // field
    String title;
    String author;
    int bookId;
    String status;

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    // class constructor i.e. parameterized
    public Book(String title, String author, int bookId, String status) {
        // referencing for caller
        this.title = title;
        this.author = author;
        this.bookId = bookId;
        this.status = status;
    }

    // class method for computation / display
    public String dispBookInfo() {
        return ("Book Title: " + this.title +
                ", Author: " + this.author +
                ", Book ID: " + this.bookId +
                ", Status: " + this.status + ".");
    }
}
