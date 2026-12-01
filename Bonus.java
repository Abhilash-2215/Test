import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int years = sc.nextInt();

        if (years >= 10)
            System.out.println("Bonus = 10000");
        else if (years >= 5)
            System.out.println("Bonus = 5000");
        else
            System.out.println("Bonus = 2000");
    }
}