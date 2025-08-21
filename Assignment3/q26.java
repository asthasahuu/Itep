import java.util.Scanner;

public class q26{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a five digit number: ");
        int num = sc.nextInt();
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            int digit = num % 10;   
            sum = sum + digit;      
            num = num / 10;         
        }
        System.out.println("Sum of digits = " + sum);
    }
}
