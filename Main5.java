class Book {
    String bookName;
    boolean available = true;

    Book(String bookName) {
        this.bookName = bookName;
    }
}

class Member {
    String memberName;

    Member(String memberName) {
        this.memberName = memberName;
    }

    void borrowBook(Book b) {
        if (b.available) {
            b.available = false;
            System.out.println(memberName + " borrowed " + b.bookName);
        } else {
            System.out.println("Book is already issued");
        }
    }

    void returnBook(Book b) {
        b.available = true;
        System.out.println(memberName + " returned " + b.bookName);
    }
}

class Library {
    void checkBook(Book b) {
        if (b.available) {
            System.out.println(b.bookName + " is available");
        } else {
            System.out.println(b.bookName + " is not available");
        }
    }
}

public class Main5 {
    public static void main(String[] args) {

        Book b = new Book("Java Programming");
        Member m = new Member("Sana");
        Library l = new Library();

        l.checkBook(b);

        m.borrowBook(b);
        l.checkBook(b);

        m.borrowBook(b);

        m.returnBook(b);
        l.checkBook(b);
    }
}