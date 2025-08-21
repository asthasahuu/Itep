import java.util.Scanner;

class q27 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length in feet: ");
        double feet = sc.nextDouble();
        double meters = feet * 0.3048;
        System.out.println("Length in meters: " + meters);

    }
}
