import java.util.Scanner;

class Prod {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter quantity: ");
        int quantity = sc.nextInt();

        System.out.print("Enter unit price: ");
        double unitPrice = sc.nextDouble();

        double totalPrice = quantity * unitPrice;

        System.out.println("Total Price = " + totalPrice);
    }
}