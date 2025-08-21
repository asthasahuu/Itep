import java.util.Scanner;
public class q17 {
    public static void main(String[] args) {
     Scanner sc = new Scanner ( System.in);   
      System.out.println("Enter the character");
      char ch= sc.next().charAt(0);
        if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z'))
            System.out.println("Its an alphabet");
     else
     System.out.println("not an alphabet");
    }
}
