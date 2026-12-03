
import java.util.Scanner;

public class Hours {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int in_h=sc.nextInt();
        int in_m=sc.nextInt();
        int out_h=sc.nextInt();
        int out_m= sc.nextInt();
        int in_min=in_h*60+in_m;
        int out_min=out_h*60+out_m;

        int totalh=(out_min-in_min)/60;
        int totalm=(out_min-in_min)%60;

        
        System.out.println("total working hours is "+totalh+"mins"+totalm);
        
    }
    
}
