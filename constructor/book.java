package constructor;

public class book {
    int bookId;
    String bookname;

    book(int id , String name){
        bookId = id;
        bookname = name;
    }

    void displayDetails(){
        System.out.println("ID: "+bookId);
        System.out.println("NAME: "+bookname);
    }
    
    public static void main(String[] args) {
        book b1 = new book(101, "basic java");
        book b2 = new book(102, "backend roadmap");
        b1.displayDetails();
        b2.displayDetails();
    }
}
