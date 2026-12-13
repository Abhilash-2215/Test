import java.util.Scanner;

public class StringRotate {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s1=sc.nextLine();
        String s2=sc.nextLine();
        String temp=s1+s1;
        if(s1.length()==s2.length() && temp.contains(s2) )
        {
            System.out.println("Rotatiom");
        }else{
            System.out.println("not rotation");
        }

    }
    
}
