package lms.ui;

import lms.model.Book;
import lms.model.DVD;
import lms.model.LibraryItem;
import lms.model.Magazine;
import lms.service.Library;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame{

    private final Library library;
    private final DefaultTableModel tableModel;
    private final JTable itemTable;

    public MainFrame(Library library){

        this.library=library;

        // Main window settings
        setTitle("Library Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(820,460);
        setLocationRelativeTo(null);

        // Main layout
        setLayout(new BorderLayout());

        // Heading NORTH
        JLabel heading=new JLabel(
                "Library Management System",
                SwingConstants.CENTER
        );
        heading.setFont(new Font("Arial",Font.BOLD,22));
        add(heading, BorderLayout.NORTH);
        // Table CENTER
        String[] columns={
                "ID","Title","Type","Detail","Status"
        };

        tableModel=new DefaultTableModel(columns,0);
        itemTable=new JTable(tableModel);

        JScrollPane scrollPane=new JScrollPane(itemTable);
        add(scrollPane,BorderLayout.CENTER);

        // Form WEST
        JPanel formPanel=new JPanel(
                new GridLayout(0,2,6,8)
        );

        formPanel.setBorder(
                BorderFactory.createTitledBorder("Add New Item")
        );

        JComboBox<String> typeComboBox =new JComboBox<>(
                new String[]{"Book", "DVD","Magazine"}
        );

        JTextField idField =new JTextField();
        JTextField titleField= new JTextField();
        JTextField detailField = new JTextField();

        JButton addItemButton =new JButton("Add Item");

        formPanel.add(new JLabel("Type:"));
        formPanel.add(typeComboBox);

        formPanel.add(new JLabel("ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Title:"));
        formPanel.add(titleField);

        formPanel.add(new JLabel("Detail:"));
        formPanel.add(detailField);

        formPanel.add(new JLabel(""));
        formPanel.add(addItemButton);

        JPanel westPanel = new JPanel(new BorderLayout());
        westPanel.add(formPanel, BorderLayout.NORTH);

        add(westPanel, BorderLayout.WEST);

        // Bottom area SOUTH
        JPanel southPanel = new JPanel(new BorderLayout());

        JLabel statusLabel = new JLabel("Ready");
        southPanel.add(statusLabel, BorderLayout.WEST);

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        JButton borrowButton = new JButton("Borrow");
        JButton returnButton = new JButton("Return");

        buttonPanel.add(borrowButton);
        buttonPanel.add(returnButton);

        southPanel.add(buttonPanel, BorderLayout.EAST);

        add(southPanel, BorderLayout.SOUTH);

        // Load existing library items into the table
        refreshTable();
    }

    private void refreshTable() {

        tableModel.setRowCount(0);

        for (LibraryItem item : library.getItems()) {

            String type = item.getClass().getSimpleName();
            String detail = "";

            if (item instanceof Book book) {
                detail = book.getAuthor();
            }
            else if (item instanceof DVD dvd) {
                detail = dvd.getDurationMinutes() + " min";
            }
            else if (item instanceof Magazine magazine) {
                detail = "Issue " + magazine.getIssueNumber();
            }

            String status;

            if (item.isBorrowed()) {
                status = "On loan";
            }
            else {
                status = "Available";
            }

            tableModel.addRow(new Object[]{
                    item.getId(),
                    item.getTitle(),
                    type,
                    detail,
                    status
            });
        }
    }
}