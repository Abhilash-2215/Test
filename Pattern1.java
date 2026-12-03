
import java.util.Scanner;

public class Pattern1
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int num1=1;
        for(int i=1;i<=num;i++)
        {
            for(int j=1;j<=i;j++)
            {
                System.out.print(num1++ +" ");
            }
            System.out.println();

        }
    }
}