package studentms;

import javax.swing.*;
import java.awt.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

public class StudentDialog extends JDialog {

    private JTextField txtId, txtName, txtDob, txtMajor, txtGpa;
    private JComboBox<String> cbGender, cbClass;
    private boolean saved = false;
    private Student student;

    private final SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

    /**
     * Constructor for Add (classOptions để show gợi ý)
     */
    public StudentDialog(Frame owner, List<String> classOptions) {
        super(owner, "Add Student", true);
        initUI(classOptions);
    }

    /**
     * Constructor for Edit (pre-fill student)
     */
    public StudentDialog(Frame owner, Student s, List<String> classOptions) {
        super(owner, "Edit Student", true);
        initUI(classOptions);
        if (s != null) {
            txtId.setText(s.getId());
            txtName.setText(s.getName());
            txtDob.setText(s.getDob());
            cbGender.setSelectedItem(s.getGender() == null ? "Male" : s.getGender());
            cbClass.setSelectedItem(s.getClassName());
            txtMajor.setText(s.getMajor());
            txtGpa.setText(String.valueOf(s.getGpa()));
        }
    }

    private void initUI(List<String> classOptions) {
        setSize(380, 340);
        setLocationRelativeTo(getOwner());
        setLayout(new BorderLayout());

        JPanel form = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.anchor = GridBagConstraints.WEST;

        int row = 0;
        addRow(form, g, row++, "ID:", txtId = new JTextField(20));
        addRow(form, g, row++, "Name:", txtName = new JTextField(20));
        addRow(form, g, row++, "DOB (dd/MM/yyyy):", txtDob = new JTextField(12));

        cbGender = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        addRow(form, g, row++, "Gender:", cbGender);

        // Class combo (editable so user can type new class)
        cbClass = new JComboBox<>();
        cbClass.setEditable(true);
        if (classOptions != null) {
            for (String c : classOptions) {
                cbClass.addItem(c);
            }
        }
        addRow(form, g, row++, "Class:", cbClass);

        addRow(form, g, row++, "Major:", txtMajor = new JTextField(15));
        addRow(form, g, row++, "GPA:", txtGpa = new JTextField(6));

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER, 12, 6));
        JButton btnSave = new JButton("Save");
        JButton btnCancel = new JButton("Cancel");
        buttons.add(btnSave);
        buttons.add(btnCancel);

        btnSave.addActionListener(e -> onSave());
        btnCancel.addActionListener(e -> {
            saved = false;
            dispose();
        });

        add(form, BorderLayout.CENTER);
        add(buttons, BorderLayout.SOUTH);
    }

    private void addRow(JPanel panel, GridBagConstraints g, int row, String label, Component comp) {
        g.gridx = 0;
        g.gridy = row;
        g.weightx = 0;
        panel.add(new JLabel(label), g);
        g.gridx = 1;
        g.weightx = 1;
        g.fill = GridBagConstraints.HORIZONTAL;
        panel.add(comp, g);
        g.fill = GridBagConstraints.NONE;
    }

    private void onSave() {
        // basic validation: id and name required
        if (txtId.getText().trim().isEmpty() || txtName.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "ID và Name không được để trống.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }

        // validate date if provided
        String dobStr = txtDob.getText().trim();
        if (!dobStr.isEmpty()) {
            try {
                sdf.setLenient(false);
                sdf.parse(dobStr);
            } catch (ParseException ex) {
                JOptionPane.showMessageDialog(this, "Ngày sinh không hợp lệ. Vui lòng dùng định dạng dd/MM/yyyy.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // validate GPA
        double gpa = 0.0;
        String gpaStr = txtGpa.getText().trim();
        if (!gpaStr.isEmpty()) {
            try {
                gpa = Double.parseDouble(gpaStr);
                if (gpa < 0.0 || gpa > 4.0) {
                    JOptionPane.showMessageDialog(this, "GPA phải trong khoảng 0.0 - 4.0", "Validation", JOptionPane.WARNING_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "GPA không hợp lệ.", "Validation", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }

        // OK tạo Student
        String id = txtId.getText().trim();
        String name = txtName.getText().trim();
        String gender = (String) cbGender.getSelectedItem();
        String className = cbClass.getEditor().getItem().toString().trim();
        String major = txtMajor.getText().trim();

        student = new Student(id, name, dobStr.isEmpty() ? "" : dobStr, gender, className, major, gpa);
        saved = true;
        dispose();
    }

    public boolean isSaved() {
        return saved;
    }

    public Student getStudent() {
        return student;
    }
}
