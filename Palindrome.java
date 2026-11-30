import java.util.*;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int num=sc.nextInt();
        int previous=num;
        int rev=0;
        int temp;
        while(num>0)
        {
            temp=num%10;
            rev=rev*10+temp;
            num=num/10;

        }
        if(rev==previous)
        {
            System.out.println("palindrome");
        }
        else{
            System.out.println("not a palnidrome");
        }
    }
    
}
