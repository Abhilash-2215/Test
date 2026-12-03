import java.util.Scanner;

public class digit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num=sc.next();
        System.out.println("first digit"+num.charAt(0));
        System.out.println("last digit:"+num.charAt(num.length()-1));
    }
    
}
