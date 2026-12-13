package lms.service;

import lms.model.Book;
import lms.model.DVD;
import lms.model.Loanable;
import lms.model.LibraryItem;
import lms.model.Member;
import lms.model.Reservable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Library{

    private final List<LibraryItem>items=new ArrayList<>();
    private final List<Member> members=new ArrayList<>();

    // Method overloading from Week 3

    public void addItem(LibraryItem item){
        items.add(item);
    }

    public void addItem(Book book){
        items.add(book);
    }
    public void addItem(DVD dvd){
        items.add(dvd);
    }
    public void addMember(Member member){
        members.add(member);
    }

    public List<LibraryItem> getItems(){
        return items;
    }

    public List<Member> getMembers(){
        return members;
    }

    public void listItems() {
        System.out.println("--- Library items ---");
        for (LibraryItem item : items) {
            System.out.println(item);
        }
    }
    public void listMembers() {
        System.out.println("--- Registered members ---");
        for (Member member : members) {
            System.out.println(member);
        }
    }

    // Polymorphism from Week 3

    public void printAllLateFees(int daysLate){
        System.out.println("--- Late fees if "
                +daysLate+ " day(s) late ---");

        for (LibraryItem item : items) {
            System.out.println(item.getTitle()
                    + ": " + item.calculateLateFee(daysLate));
        }
    }

    // New Week 4 methods

    public void lend(Loanable thing, Member member) {
        thing.loan(member);
    }

    public void reserveIfPossible(LibraryItem item, Member member) {

        if (item instanceof Reservable reservable) {
            reservable.reserve(member);
        } else {
            System.out.println(
                    item.getTitle() + " cannot be reserved."
            );
        }
    }

    public void printMembersByActivity() {

        List<Member> sortedMembers = new ArrayList<>(members);

        Collections.sort(sortedMembers);

        System.out.println("--- Members ranked by activity ---");

        for (Member member : sortedMembers) {
            System.out.println(
                    member.getName()
                            + " (" + member.getBorrowedCount()
                            + " borrowed)"
            );
        }
    }
}