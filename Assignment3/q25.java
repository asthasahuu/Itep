import java.util.Scanner;

public class q25{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 4 number: ");
        int num = sc.nextInt();
        int d1 = num / 1000;            
        int d2 = (num / 100) % 10;       
       int d3 = (num / 10) % 10;        
        int d4 = num % 10;               

        int sum = d1 + d2 + d3 + d4;
        System.out.println("Sum of digits = " + sum);
    }
}
