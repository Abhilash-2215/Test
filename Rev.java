import java.util.Scanner;

public class Rev {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int digit=0,orig=num;int rev=0;
        while(num>0)
        {
            digit=num%10;
            rev=rev*10+digit;
            num/=10;
            
        }
        System.out.println(rev);
    }
    
}
