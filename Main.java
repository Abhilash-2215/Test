class Employee {
    int empId;
    String name;
    String department;
    double basicSalary;

    Employee(int empId, String name, String department, double basicSalary) {
        this.empId = empId;
        this.name = name;
        this.department = department;
        this.basicSalary = basicSalary;
    }

    void salaryReport() {
        double hra = basicSalary * 0.20;  
        double da = basicSalary * 0.10;   
        double grossSalary = basicSalary + hra + da;

        double deduction = grossSalary * 0.05; 
        double netSalary = grossSalary - deduction;

        System.out.println("\n----- Employee Salary Report -----");
        System.out.println("Employee ID : " + empId);
        System.out.println("Name        : " + name);
        System.out.println("Department  : " + department);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("HRA         : " + hra);
        System.out.println("DA          : " + da);
        System.out.println("Gross Salary: " + grossSalary);
        System.out.println("Deduction   : " + deduction);
        System.out.println("Net Salary  : " + netSalary);
    }
}

public class Main {
    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Abhi", "CSE", 30000);
        Employee e2 = new Employee(102, "Bharath", "ECE", 40000);
        Employee e3 = new Employee(103, "Rahul", "IT", 50000);

        e1.salaryReport();
        e2.salaryReport();
        e3.salaryReport();
    }
}