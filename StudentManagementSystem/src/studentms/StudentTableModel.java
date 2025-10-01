package studentms;

import javax.swing.table.AbstractTableModel;
import java.util.List;

public class StudentTableModel extends AbstractTableModel {

    private String[] columnNames = {"ID", "Name", "DOB", "Gender", "Class", "Major", "GPA"};
    private List<Student> students;

    public StudentTableModel(List<Student> students) {
        this.students = students;
    }

    // cập nhật lại toàn bộ danh sách
    public void setStudents(List<Student> students) {
        this.students = students;
        fireTableDataChanged();
    }

    // lấy student tại hàng i
    public Student getStudentAt(int row) {
        if (students == null || row < 0 || row >= students.size()) {
            return null;
        }
        return students.get(row);
    }

    @Override
    public int getRowCount() {
        return students == null ? 0 : students.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Student s = students.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return s.getId();
            case 1:
                return s.getName();
            case 2:
                return s.getDob();
            case 3:
                return s.getGender();
            case 4:
                return s.getClassName();
            case 5:
                return s.getMajor();
            case 6:
                return s.getGpa();
            default:
                return null;
        }
    }
}
