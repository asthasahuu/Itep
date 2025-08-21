import java.util.Scanner;
public class q12 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the character:");
    char ch = sc.next().charAt(0);

    char loweercase =Character.toLowerCase(ch);
    System.out.println("lower case:"+loweercase);
}    
}
