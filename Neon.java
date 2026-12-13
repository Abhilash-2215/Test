import java.util.Scanner;
public class Neon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int square=num*num;
        int digit=0;int sum=0;
        while(square>0)
        {
            digit=square%10;
            sum+=digit;
            square/=10;
        }
        if(sum==num)
        {
            System.out.println("neon number");
        }
        else{
            System.out.println("not an neon number");
        }


    }
    
}
