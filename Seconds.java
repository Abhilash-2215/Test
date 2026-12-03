
import java.util.Scanner;

public class Seconds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int day=sc.nextInt();
        int hours=sc.nextInt();
        int mins=sc.nextInt();

        int daysSeconds=day*86400;
        int hourseconds=hours*3600;
        int minssec=mins*60;
        int total=daysSeconds+hourseconds+minssec;
        System.out.println(total);
    }
    
}
