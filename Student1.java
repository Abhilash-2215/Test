public class Student1 {
    int studentId;
    String studentName;
    void displayDEtails()
    {
        System.out.println(studentId+studentName);
    }
    
}
class ScholarshipStudent extends Student1
{
    int scholarshipAmount=10000;
    @Override 
    void displayDEtails()
    {
        System.out.println(studentId);
        System.out.println(studentName);
        System.out.println(scholarshipAmount);
    }
}
class Main{
    public static void main(String[] args) {
        ScholarshipStudent s= new ScholarshipStudent();
        s.studentId=1;     s.studentName="Abhi";
        s.displayDEtails();
    }
}
