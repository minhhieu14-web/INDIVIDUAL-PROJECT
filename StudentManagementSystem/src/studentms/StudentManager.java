package studentms;

import java.util.*;
import java.util.stream.Collectors;

public class StudentManager {

    private List<Student> students = new ArrayList<>();

    public List<Student> getStudents() {
        return students;
    }

    public void addStudent(Student s) {
        students.add(s);
    }

    public void updateStudent(int index, Student s) {
        students.set(index, s);
    }

    public void deleteStudent(int index) {
        students.remove(index);
    }

    public List<Student> searchStudent(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return new ArrayList<>(students);
        }
        String lower = keyword.toLowerCase();
        return students.stream()
                .filter(s -> (s.getId() != null && s.getId().toLowerCase().contains(lower))
                || (s.getName() != null && s.getName().toLowerCase().contains(lower))
                || (s.getClassName() != null && s.getClassName().toLowerCase().contains(lower)))
                .collect(Collectors.toList());
    }
}
