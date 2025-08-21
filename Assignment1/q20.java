import java.util.Scanner;
public class q20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter marks of 1 subject");
        int s1 = sc.nextInt();
        System.out.println("Enter marks of 2 subject");
        int s2 = sc.nextInt();
          System.out.println("Enter marks of 3 subject");
        int s3 = sc.nextInt();
          System.out.println("Enter marks of 4 subject");
        int s4= sc.nextInt();
          System.out.println("Enter marks of 5 subject");
        int s5 = sc.nextInt();

   float percentage = (s1+s2+s3+s4+s5)/5.0f;
   if(percentage>=75 && percentage<=100 )
   System.out.println("yes");
   else
   System.out.println("not");

    }
}
