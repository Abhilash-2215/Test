
import java.util.Scanner;

public class num {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int hi=sc.nextInt();
        for (int i =0; i < hi; i++) {
            if(i%2==0&& i%5==0)
            {
                System.out.println(i);
            }
            
        }
    }
    
}
