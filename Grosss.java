import java.util.Scanner;

public class Grosss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter basic salary:");
        double sal=sc.nextDouble();
        System.out.println("enter hra:");
        double hra=sc.nextDouble();
        System.out.println("enter da:");
        double da= sc.nextDouble();

        double gross=sal+hra+da;
        System.out.println(gross);
    }
    
}
