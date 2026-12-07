
import java.util.ArrayList;

class Employee {
    private String name;

    Employee(String name) {
        this.name = name;
    }

    String getName() {
        return name;
    }
}

class ProjectManager extends Employee {
    ProjectManager(String name) {
        super(name);
    }
}

class Project {
    private String projectName;
    private int duration;
    private String status;
    ArrayList<Employee> employees = new ArrayList<>();

    Project(String projectName, int duration, String status) {
        this.projectName = projectName;
        this.duration = duration;
        this.status = status;
    }

    void addEmployee(Employee e) {
        for (Employee emp : employees) {
            if (emp.getName().equals(e.getName())) {
                System.out.println("Employee already allocated");
                return;
            }
        }
        employees.add(e);
    }

    void display() {
        System.out.println("Project: " + projectName);
        System.out.println("Duration: " + duration + " months");
        System.out.println("Status: " + status);
        System.out.println("Team Members:");
        for (Employee e : employees) {
            System.out.println(e.getName());
        }
    }
}

class Team {
    Project project;

    Team(Project project) {
        this.project = project;
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee("Abhi");
        Employee e2 = new Employee("Ravi");

        Project p = new Project("Library System", 6, "Ongoing");

        p.addEmployee(e1);
        p.addEmployee(e2);
        p.addEmployee(e1); 
        p.display();
    }
}