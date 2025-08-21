import java.util.Scanner;

public class q33 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 3 digit number: ");
        int num = sc.nextInt();
        int last2 = num % 100;   
        int rounded;
        if (last2 >= 50) {
            rounded = num + (100 - last2); 
        } else {
            rounded = num - last2; 
        }
        System.out.println("Rounded number = " + rounded);
    }
}

