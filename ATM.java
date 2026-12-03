import java.util.Scanner;

public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1010;
        int attempts = 3;

        while (attempts > 0) {
            System.out.print("Enter PIN: ");
            int user = sc.nextInt();

            if (user == pin) {
                System.out.println("Access Granted");
                sc.close();
                return;
            } else {
                attempts--;
                if (attempts > 0) {
                    System.out.println("Incorrect PIN. " + attempts + " chances left");
                }
            }
        }

        System.out.println("Account Temporarily Locked");
        sc.close();
    }
}