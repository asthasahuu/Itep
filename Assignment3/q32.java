import java.util.Scanner;

public class q32 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a two-digit number: ");
        int num = sc.nextInt();
        int lastDigit = num % 10;
        int round;
        if (lastDigit < 5) {
            round = num - lastDigit;  
        } else {
            round = num + (10 - lastDigit);  
        }
        System.out.println("Rounded number = " + round);
    }
}
