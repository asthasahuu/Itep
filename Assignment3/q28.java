
import java.util.Scanner;

public class q28{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 5 digit number: ");
        int num = sc.nextInt();

        int first = num / 10000;         
        int last = num % 10;              
        int middle = (num % 10000) / 10;
        int swapped = (last * 10000) + (middle * 10) + first;
        System.out.println("After swap: " + swapped);
    }
}
