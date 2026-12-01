import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = Math.abs(sc.nextInt());

        if (n >= 10 && n <= 99)
            System.out.println("Two Digit Number");
        else if (n >= 100 && n <= 999)
            System.out.println("Three Digit Number");
        else if (n > 999)
            System.out.println("More Than Three Digits");
        else
            System.out.println("Single Digit Number");
    }
}