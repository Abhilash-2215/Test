class Book {
    String title;
    boolean available = true;

    Book(String title) {
        this.title = title;
    }
}

class Member {
    String name;

    Member(String name) {
        this.name = name;
    }
}

public class Library {
    public static void main(String[] args) {
        Book b = new Book("Java");
        Member m = new Member("Abhi");

        if (b.available) {
            b.available = false;
            System.out.println(m.name + " borrowed " + b.title);
        } else {
            System.out.println("Book already issued");
        }

        b.available = true;
        System.out.println(m.name + " returned " + b.title);
    }
}