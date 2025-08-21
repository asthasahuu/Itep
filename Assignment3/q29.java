import java.util.Scanner;

public class q29{
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Basic Salary: ");
        double basic = sc.nextDouble();

        double ta = 0.10 * basic;     
        double pf = 0.078 * basic;
        double da = 500;             

        double gs = basic + ta + da;
        double ns = gs - pf;
        System.out.println("Gross Salary = " + gs);
        System.out.println("Net Salary   = " + ns);
    }
}
