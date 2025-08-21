import java.util.Scanner;

 class q36 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 4-digit number: ");
        int num = sc.nextInt();
        int greatest = 0;
        int smallest = 9;

        int n = num;  
        while (n > 0) {
            int digit = n % 10;   
            if (digit > greatest) {
                greatest = digit;
            }
            if (digit < smallest) {
                smallest = digit;
            }
            n = n / 10;  
        }
        System.out.println("Greatest digit: " + greatest);
        System.out.println("Smallest digit: " + smallest);
    }
}
