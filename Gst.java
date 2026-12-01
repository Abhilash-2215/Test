import java.util.Scanner;

public class Gst {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double price = sc.nextDouble();
        double gst = sc.nextDouble();

        double totalPrice = price + (price * gst / 100);

        System.out.println("Total Price: " + totalPrice);
    }
}