
import java.util.Scanner;

public class Months {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        int month=sc.nextInt();

        if(month ==4 || month==6 || month==9 ||month==11)
        {
            System.out.println("30 days");

        }
        else if(month==2)
        {
            System.out.println("28/29 days");
        }
        else if(month >=1 && month<=12)
        {
            System.out.println("invaid month");
        
        }
        else{
            System.out.println("invalid month");
        }
    }
    
}
