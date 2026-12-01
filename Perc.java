import java.util.Scanner;
public class Perc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sub1=sc.nextInt();
        int sub2=sc.nextInt();
        int sub3=sc.nextInt();
        int sub4=sc.nextInt();
        int sub5=sc.nextInt();
        int total=(sub1+sub2+sub3+sub4+sub5)/5;

        int peren=total/100*100;System.out.println("total percentage is :"+total+"%");
    }
    
}
