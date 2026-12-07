import java.util.Scanner;

public class Salary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Monthly Salary: ");
        double salary = sc.nextDouble();

        System.out.print("Enter Total Working Days: ");
        int totalDays = sc.nextInt();

        System.out.print("Enter Days Attended: ");
        int attendedDays = sc.nextInt();

        double salaryPerDay = salary / totalDays;
        double payableSalary = salaryPerDay * attendedDays;

        System.out.println("Salary Per Day: " + salaryPerDay);
        System.out.println("Payable Salary: " + payableSalary);
    }
}