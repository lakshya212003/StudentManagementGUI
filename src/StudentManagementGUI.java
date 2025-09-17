import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class StudentManagementGUI extends JFrame {
    private StudentManagement sm = new StudentManagement();

    private JTextField rollField, nameField, ageField, marksField;
    private DefaultTableModel tableModel;
    private JTable table;

    public StudentManagementGUI() {
        setTitle("🎓 Student Management System");
        setSize(700, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // 🔹 Input Panel (Top)
        JPanel inputPanel = new JPanel(new GridLayout(2, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Enter Student Details"));

        rollField = new JTextField();
        nameField = new JTextField();
        ageField = new JTextField();
        marksField = new JTextField();

        inputPanel.add(new JLabel("Roll No:"));
        inputPanel.add(rollField);
        inputPanel.add(new JLabel("Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Marks:"));
        inputPanel.add(marksField);

        // 🔹 Table (Center)
        String[] columns = {"Roll No", "Name", "Age", "Marks"};
        tableModel = new DefaultTableModel(columns, 0);
        table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        // 🔹 Buttons (Bottom)
        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        JButton addBtn = new JButton("Add");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");
        JButton viewBtn = new JButton("View All");

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(viewBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(buttonPanel, BorderLayout.SOUTH);

        // 🔹 Button Actions
        addBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                double marks = Double.parseDouble(marksField.getText());

                sm.addStudent(new Student(roll, name, age, marks));
                tableModel.addRow(new Object[]{roll, name, age, marks});
                clearFields();
                JOptionPane.showMessageDialog(this, "✅ Student Added Successfully!");
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠ Please enter valid details!");
            }
        });

        updateBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                String name = nameField.getText();
                int age = Integer.parseInt(ageField.getText());
                double marks = Double.parseDouble(marksField.getText());

                if (sm.updateStudent(roll, name, age, marks)) {
                    refreshTable();
                    JOptionPane.showMessageDialog(this, "✅ Student Updated!");
                } else {
                    JOptionPane.showMessageDialog(this, "⚠ Student Not Found!");
                }
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠ Invalid Input!");
            }
        });

        deleteBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                if (sm.deleteStudent(roll)) {
                    refreshTable();
                    JOptionPane.showMessageDialog(this, "✅ Student Deleted!");
                } else {
                    JOptionPane.showMessageDialog(this, "⚠ Student Not Found!");
                }
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠ Enter Roll No to delete!");
            }
        });

        searchBtn.addActionListener(e -> {
            try {
                int roll = Integer.parseInt(rollField.getText());
                Student s = sm.searchStudent(roll);
                if (s != null) {
                    JOptionPane.showMessageDialog(this,
                            "Found:\nRoll: " + s.getRollNo() + "\nName: " + s.getName()
                                    + "\nAge: " + s.getAge() + "\nMarks: " + s.getMarks());
                } else {
                    JOptionPane.showMessageDialog(this, "⚠ Student Not Found!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "⚠ Enter Roll No to search!");
            }
        });

        viewBtn.addActionListener(e -> refreshTable());
    }

    private void clearFields() {
        rollField.setText("");
        nameField.setText("");
        ageField.setText("");
        marksField.setText("");
    }

    private void refreshTable() {
        tableModel.setRowCount(0);
        for (Student s : sm.getAllStudents()) {
            tableModel.addRow(new Object[]{s.getRollNo(), s.getName(), s.getAge(), s.getMarks()});
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StudentManagementGUI().setVisible(true));
    }
}


