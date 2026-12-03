
import java.util.Scanner;

public class Fuel {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int distance=sc.nextInt();
        int mielage=sc.nextInt();
        int fuelprice=100;
        System.out.println((distance/mielage)*fuelprice);

    }   
    
}
