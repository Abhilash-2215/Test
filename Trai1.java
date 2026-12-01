import java.util.Scanner;

public class Trai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        if(a==b && b==c)
        {
            System.out.println("euqi trai");
        }
        else if (a==b || b==c || a==c){
            System.out.println("isoceles ");
        }
        else{
            System.out.println("scalane");
        }
        
    }
    
}
