
import java.util.Scanner;

public class Equilibrium {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n=sc.nextInt();
        int arr[] = new int [n];int total=0;
        for(int i=0;i<arr.length;i++)
        {
            arr[i]=sc.nextInt();
            total+=arr[i];
        }int ls=0;
        for(int i=0;i<arr.length;i++)
        {
            int rs=total-ls-arr[i];
            if(ls==rs)
            {
                System.out.println("equal at :"+i);
                return;
            }
            ls+=arr[i];
        }System.out.println("no equilibrium found");
    }
    
}
