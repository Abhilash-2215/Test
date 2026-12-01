import java.util.Scanner;

class Div {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        int remainder = num1 % num2;

        System.out.println("Remainder = " + remainder);
    }
}