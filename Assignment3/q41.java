import java.util.Scanner;
 class q41 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter 3 digit number: ");
        int num = sc.nextInt();
        int original = num;
        int count = 0, temp = num;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        int sum = 0;
        temp = num;
        while (temp > 0) {
            int digit = temp % 10;
            sum = sum + (int)Math.pow(digit, count); 
            temp = temp / 10;
        }

        if (sum == original) {
            System.out.println(original + " is an Armstrong number.");
        } else {
            System.out.println(original + " is NOT an Armstrong number.");
        }
    }
}
