package librarymanagementsystem;

// main method class
class LibraryManagement {
    public static void main(String[] args) {
        // object instantiation & calling the constructor
        Book bk = new Book("Java Programming", "James Gosling", 101, "Borrowed");

        System.out.println(bk.dispBookInfo());
    }
}
