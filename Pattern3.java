
import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        for(int i=1;i<n;i++){
            for(int j=n-i;j>=0;j--){
                System.out.println(" ");
            }
            for(int j=i;j<=i;j--){
                System.out.println();
            }
        }

    }
    
}
