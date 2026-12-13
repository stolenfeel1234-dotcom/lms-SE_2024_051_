package lms;
import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;

public class Main {

    public static void main(String[] args){

        Library library =new Library();

        // create library items

        Book book=new Book(
                "B001",
                "Clean Code",
                "Robert C. Martin"
        );

        DVD dvd =new DVD(
                "D001",
                "Introduction to Algorithms",
                120
        );

        Magazine magazine=new Magazine(
                "M001",
                "Software Weekly",
                25
        );

        //add items to library

        library.addItem(book);
        library.addItem(dvd);
        library.addItem(magazine);

        //create members

        Student student=new Student(
                "M001",
                "Nadeesha Perera"
        );

        Staff staff = new Staff(
                "M002",
                "Mr. Kasun Silva"
        );

        library.addMember(student);
        library.addMember(staff);

        //print late fees

        library.printAllLateFees(3);

        //lending tests

        System.out.println("---Loans ---");

        library.lend(book, student);

        // this should be refused because the book is already borrowed.
        library.lend(book,staff);

        library.lend(dvd,staff);
        library.lend(magazine,staff);

        // reservation tests

        System.out.println("--- Reservations ---");

        library.reserveIfPossible(book,staff);
        library.reserveIfPossible(dvd,staff);

        // member ranking

        library.printMembersByActivity();
    }
}