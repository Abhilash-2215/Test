import java.util.Scanner;

public class Amount {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter initial amount: ");
        double totalAmount = sc.nextDouble();

        System.out.print("Enter price of product 1: ");
        double prod1 = sc.nextDouble();

        System.out.print("Enter price of product 2: ");
        double prod2 = sc.nextDouble();

        double remainingBalance = totalAmount - (prod1 + prod2);

        System.out.println("Remaining balance: " + remainingBalance);
        sc.close();
    }
}