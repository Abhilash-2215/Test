import java.util.*;
public class Year {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int days=sc.nextInt();

        int years=days/365;

        int remainingdays=days%365;

        int weeks=remainingdays/7;
        int days1=remainingdays%7;

        System.out.println("years:"+years);
        System.out.println("weeks:"+weeks);
        System.out.println("days:"+days1);
        
    }
    
}
