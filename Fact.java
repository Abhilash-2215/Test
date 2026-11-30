import java.util.*;

public class Fact {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int fact=1;
        while(num>0)
        {
            if(num==0)
            {
                System.out.println("fact is 1");
            }
            fact*=num;
            num--;
        }
        System.out.println("Factorial:"+fact);
    }
    
}
