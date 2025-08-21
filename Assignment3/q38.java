import java.util.Scanner;
 class q38 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter marks of Subject 1: ");
        int m1 = sc.nextInt();
        System.out.print("Enter marks of Subject 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter marks of Subject 3: ");
        int m3 = sc.nextInt();
        double average = (m1 + m2 + m3) / 3.0;
        if (m1 > 75 && m2 > 75 && m3 > 75 && average > 80) {
            System.out.println("Result: Pass");
        } else {
            System.out.println("Result: Fail");
        }
    }
}
