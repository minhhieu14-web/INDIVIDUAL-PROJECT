package studentms;

import javax.swing.*;
import java.awt.*;

public class MainFrame extends JFrame {

    private StudentManager manager;
    private StudentTableModel tableModel;
    private JTable table;
    private JTextField txtSearch;

    public MainFrame() {
        setTitle("Student Management System");
        setSize(900, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        manager = new StudentManager();
        tableModel = new StudentTableModel(manager.getStudents());
        table = new JTable(tableModel);

        JScrollPane scrollPane = new JScrollPane(table);

        // Panel điều khiển
        JPanel controlPanel = new JPanel();
        JButton btnAdd = new JButton("Add");
        JButton btnEdit = new JButton("Edit");
        JButton btnDelete = new JButton("Delete");
        JButton btnShowAll = new JButton("Show All");
        txtSearch = new JTextField(15);
        JButton btnSearch = new JButton("Search");

        controlPanel.add(btnAdd);
        controlPanel.add(btnEdit);
        controlPanel.add(btnDelete);
        controlPanel.add(new JLabel("Keyword:"));
        controlPanel.add(txtSearch);
        controlPanel.add(btnSearch);
        controlPanel.add(btnShowAll);

        add(scrollPane, BorderLayout.CENTER);
        add(controlPanel, BorderLayout.SOUTH);

        // Sự kiện
        btnAdd.addActionListener(e -> addStudentDialog());
        btnEdit.addActionListener(e -> editStudentDialog());
        btnDelete.addActionListener(e -> deleteStudent());
        btnSearch.addActionListener(e -> searchStudent());
        btnShowAll.addActionListener(e -> tableModel.setStudents(manager.getStudents()));
    }

    private void addStudentDialog() {
        Student s = inputStudent(null);
        if (s != null) {
            manager.addStudent(s);
            tableModel.setStudents(manager.getStudents()); // chỉ refresh, không add lần 2
        }
    }

    private void editStudentDialog() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to edit!");
            return;
        }
        Student old = tableModel.getStudentAt(row);
        Student updated = inputStudent(old);
        if (updated != null) {
            manager.updateStudent(row, updated);
            tableModel.setStudents(manager.getStudents());
        }
    }

    private void deleteStudent() {
        int row = table.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Select a student to delete!");
            return;
        }
        int confirm = JOptionPane.showConfirmDialog(this, "Delete selected student?", "Confirm", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            manager.deleteStudent(row);
            tableModel.setStudents(manager.getStudents());
        }
    }

    private void searchStudent() {
        String keyword = txtSearch.getText().trim();
        tableModel.setStudents(manager.searchStudent(keyword));
    }

    private Student inputStudent(Student s) {
        JTextField txtId = new JTextField(s == null ? "" : s.getId());
        JTextField txtName = new JTextField(s == null ? "" : s.getName());
        JTextField txtDob = new JTextField(s == null ? "" : s.getDob());
        JTextField txtGender = new JTextField(s == null ? "" : s.getGender());
        JTextField txtClass = new JTextField(s == null ? "" : s.getClassName());
        JTextField txtMajor = new JTextField(s == null ? "" : s.getMajor());
        JTextField txtGpa = new JTextField(s == null ? "" : String.valueOf(s != null ? s.getGpa() : ""));

        JPanel panel = new JPanel(new GridLayout(0, 2));
        panel.add(new JLabel("ID:"));
        panel.add(txtId);
        panel.add(new JLabel("Name:"));
        panel.add(txtName);
        panel.add(new JLabel("DOB:"));
        panel.add(txtDob);
        panel.add(new JLabel("Gender:"));
        panel.add(txtGender);
        panel.add(new JLabel("Class:"));
        panel.add(txtClass);
        panel.add(new JLabel("Major:"));
        panel.add(txtMajor);
        panel.add(new JLabel("GPA:"));
        panel.add(txtGpa);

        int result = JOptionPane.showConfirmDialog(this, panel,
                (s == null ? "Add Student" : "Edit Student"),
                JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION) {
            try {
                return new Student(
                        txtId.getText().trim(),
                        txtName.getText().trim(),
                        txtDob.getText().trim(),
                        txtGender.getText().trim(),
                        txtClass.getText().trim(),
                        txtMajor.getText().trim(),
                        Double.parseDouble(txtGpa.getText().trim())
                );
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Invalid input!", "Error", JOptionPane.ERROR_MESSAGE);
                return null;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainFrame().setVisible(true));
    }
}
