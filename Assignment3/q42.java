import java.util.Scanner;

 class q42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1 to 4 digits): ");
        int num = sc.nextInt();
        int rounded = 0;
        if (num >= 1 && num <= 9) {
            rounded = num;
        } else if (num >= 10 && num <= 99) {
            rounded = ((num + 5) / 10) * 10;
        } else if (num >= 100 && num <= 999) {
            rounded = ((num + 50) / 100) * 100;
        } else if (num >= 1000 && num <= 9999) {
            rounded = ((num + 500) / 1000) * 1000;
        } else {
            System.out.println("Number is not between 1 and 4 digits.");
            return;
        }
        System.out.println("Rounded number = " + rounded);
    }
}
