package lms;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Magazine;
import lms.model.Student;
import lms.model.Staff;
import lms.service.Library;
import lms.ui.MainFrame;

import javax.swing.SwingUtilities;

public class GuiMain {

    public static void main(String[] args) {

        Library library = new Library();


        library.addItem(new Book("B001", "Clean Code", "Robert C. Martin"));
        library.addItem(new Book("B002", "Effective Java", "Joshua Bloch"));
        library.addItem(new DVD("D001", "Java Programming", 120));
        library.addItem(new Magazine("M001", "Tech Monthly", 42));

        library.addMember(new Student("S001", "Nadeesha Perera"));
        library.addMember(new Staff("S002", "Kasun Silva"));


        SwingUtilities.invokeLater(
                () -> new MainFrame(library).setVisible(true)
        );
    }
}