import java.util.Scanner;

class q15{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num > 50 && num < 100) {
            System.out.println(num + " between 50 and 100.");
        } else {
            System.out.println(num + " does notbeween 50 and 100.");
        }
    }
}

