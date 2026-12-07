public class Student {
    int stuid;
    String name;
    String dept;
    int m1, m2, m3;
    int total;
    double percentage;

    Student(int stuid, String name, String dept, int m1, int m2, int m3) {
        this.stuid = stuid;
        this.name = name;
        this.dept = dept;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;

        total = m1 + m2 + m3;
        percentage = total / 3.0;
    }

    void marks() {
        if (percentage >= 35) {
            System.out.println("Pass");
        } else {
            System.out.println("Fail");
        }
    }

    void display() {
        System.out.println("Student ID: " + stuid);
        System.out.println("Name: " + name);
        System.out.println("Department: " + dept);
        System.out.println("Marks in Subject 1: " + m1);
        System.out.println("Marks in Subject 2: " + m2);
        System.out.println("Marks in Subject 3: " + m3);
        System.out.println("Total Marks: " + total);
        System.out.println("Percentage: " + percentage);
    }
}

class Main {
    public static void main(String[] args) {
        Student s = new Student(1, "Abhi", "CSE", 50, 60, 70);

        s.display();
        s.marks();
    }
}