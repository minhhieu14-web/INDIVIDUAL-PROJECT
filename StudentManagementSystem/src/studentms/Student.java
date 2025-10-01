package studentms;

public class Student {

    private String id;
    private String name;
    private String dob;
    private String gender;
    private String className;
    private String major;
    private double gpa;

    public Student(String id, String name, String dob, String gender,
            String className, String major, double gpa) {
        this.id = id;
        this.name = name;
        this.dob = dob;
        this.gender = gender;
        this.className = className;
        this.major = major;
        this.gpa = gpa;
    }

    // getter setter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getClassName() {
        return className;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }
}
