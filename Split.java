
import java.util.Scanner;

public class Split {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double bill=sc.nextDouble();
        double persons=sc.nextInt();
        System.out.println("total share per person is:"+(bill/persons));

    }
    
}
