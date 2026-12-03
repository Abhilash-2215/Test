import java.util.Scanner;

public class Selling
{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("selling price");
        int price=sc.nextInt();
        System.out.println("enter profit peercentage");
        int percentgae=sc.nextInt();
        int profamount=(price*percentgae)/100;
        int total=price+profamount;
        System.out.println("totalprice:"+total);
    }
}