import java.util.Scanner;

class q28 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length in millimeters: ");
        double mm = sc.nextDouble();

        double inches = mm / 25.4;

        System.out.println("Length in inches: " + inches);

        sc.close();
    }
}
