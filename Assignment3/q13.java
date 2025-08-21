import java.util.Scanner;

class  q13{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num % 75 == 0) {
            System.out.println(num + " is divisible by 75.");
        } else {
            System.out.println(num + " is NOT divisible by 75.");
        }
    }
}
