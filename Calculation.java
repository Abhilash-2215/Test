import java.util.Scanner;
public class Calculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nrm=sc.nextInt();
        int pay=nrm*200;
        int ot=sc.nextInt();
        int op=ot*300;

        System.out.println("total pay is:"+(pay+op));
    }
    
}
