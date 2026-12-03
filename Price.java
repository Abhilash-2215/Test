import java.util.Scanner;

public class Price {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter old price");
        int old=sc.nextInt();
        System.out.println("enter new price");
        int newPrice =sc.nextInt();
        int diff =newPrice-old;
        System.out.println("incr in % is:"+(diff/old)*100+"%");

    }
    
}
