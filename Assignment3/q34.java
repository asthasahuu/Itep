import java.util.Scanner;

class q34 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a 5 digit number: ");
        int num = sc.nextInt();
        int evenCount = 0, oddCount = 0;
        while (num > 0) {
            int digit = num % 10;
            if (digit % 2 == 0) {
                evenCount++;       
            } else {
                oddCount++;       
            }
            num = num / 10;        
        }
        System.out.println("Even digits: " + evenCount);
        System.out.println("Odd digits: " + oddCount);
    }
}
