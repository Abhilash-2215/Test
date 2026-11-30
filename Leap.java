import java.util.*;

public class Leap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        if (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
            System.out.println("Leap Year : " + year);
        } else {
            System.out.println("Not a Leap Year : " + year);
        }
    }
}