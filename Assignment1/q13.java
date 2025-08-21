import java.util.Scanner;
public class q13{
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the character:");
    char ch = sc.next().charAt(0);

    char uppercase =Character.toUpperCase(ch);
    System.out.println("lower case:"+uppercase);
}    
}
