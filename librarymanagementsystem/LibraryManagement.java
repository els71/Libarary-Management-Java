package librarymanagementsystem;

// main method class
class LibraryManagement {
    public static void main(String[] args) {
        // object instantiation & calling the constructor
        Book bk = new Book("Crime and Punishment", "Fyodor Dostoevsky", 101, 45.50);

        System.out.println(bk.dispBookInfo());
    }
}