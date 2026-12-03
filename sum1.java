
import java.util.Scanner;

public class sum1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int sum=0;
        while(num>0)
        {
            int digit=num%10;
            sum+=digit;
            num=num/10;
        }
        System.out.println(sum);

    }
    
}
