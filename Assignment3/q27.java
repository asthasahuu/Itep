import java.util.Scanner;

 class q27{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a six digit number: ");
        int num = sc.nextInt();
        int lastDigit = num % 10;        
        int firstDigit = num / 100000; 
        int sum = firstDigit + lastDigit;
        System.out.println("Sum of first and last digit :" + sum);
    }
}

