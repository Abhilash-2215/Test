public class Student {
    private int studentId;
    private String studentName;
    private int marks;
    public Student(int studentId, String studentName, int marks) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.marks = marks;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public int getMarks() {
        return marks;
    }

    public void setMarks(int marks) {
        this.marks = marks;
    }
    void displayDetails()
        {
            System.out.println(studentId);
            System.out.println(studentName);
            System.out.println(marks);
        }
    
}
class Main{
    public static void main(String[] args) {
        Student s = new Student(1,"ABHI",100);
       
        s.displayDetails();
    }
}
