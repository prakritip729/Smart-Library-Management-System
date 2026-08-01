package librarymanagement;

public class Student {

    private int studentId;
    private String studentName;
    private String branch;
    private String year;

    public Student(int studentId, String studentName, String branch, String year) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.branch = branch;
        this.year = year;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getBranch() {
        return branch;
    }

    public String getYear() {
        return year;
    }

    public void displayStudent() {

        System.out.println("==============================");
        System.out.println("Student ID    : " + studentId);
        System.out.println("Student Name  : " + studentName);
        System.out.println("Branch        : " + branch);
        System.out.println("Year          : " + year);
        System.out.println("==============================");
    }
}