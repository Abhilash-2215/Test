import java.util.Scanner;
public class Armstrong {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int digit=0,orig=num;int rev=0;
        while(num>0)
        {
            digit=num%10;
            rev+=digit*digit*digit;
            num/=10;
            
        }
        if(orig==rev)
        {
            System.out.println("Armstrong");
        }
        else{
            System.out.println("not Armstrong");
        }
    }
    
}

    
