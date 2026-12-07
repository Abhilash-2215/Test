import java.util.Scanner;

public class Train {public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int age=sc.nextInt();
    int distance=sc.nextInt();

    System.out.println("1.sleeper");
    System.out.println("2.AC");
    System.out.println("3.General");

    int ch = sc.nextInt();
    double price=0;

    switch (ch) {
        case 1:
             price =2.0;
            break;
        case 2:
             price =3.0;
            break;
        case 3:
             price =1.0;
            break;
        default:
            System.out.println("enter valid choice");;
    }
    double fare=distance*price;
    if(age<12)
    {
        fare=fare*0.5;
    }
    else if(age>60)
    {
        fare=fare*0.7;
    }
   System.out.println("ticket fare :"+fare); 
   sc.close();
}
    
}
