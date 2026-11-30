import java.util.Scanner;
public class Table {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for(int i=0;i<10;i++)
        {
            System.out.println(num+"X"+i+"="+i*num);
        }
    }
    
}
