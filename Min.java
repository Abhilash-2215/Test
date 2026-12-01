import java.util.Scanner;

public class Min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter total mins:");
        int min=sc.nextInt();
        int hours=min/60;
        int remmin=min%60;
        
        System.out.println("hours:"+hours);
        System.out.println("mins:"+remmin);



        

    }
    
}
