
import java.util.Scanner;

public class Smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a=sc.nextInt(),b=sc.nextInt(),c=sc.nextInt();
        if(a<b && b<c)
        {
            System.out.println("a is smaller");
        }
        else if(b<a)
        {
            System.out.println("b is smaller");
        }
        else{
            System.out.println("C is smaller");
        }
    }
    
}
