import java.util.Scanner;
 class q30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Principal amount: ");
        double P = sc.nextDouble();

        System.out.print("Enter Rate of interest (%): ");
        double R = sc.nextDouble();

        System.out.print("Enter Time (in years): ");
        double T = sc.nextDouble();

        if(P>=500) {
         double amount = P * Math.pow((1 + R / 100), T);
        double CI = amount - P;
        System.out.println("compound interest:"+CI);
        }
        else{
       double si= ((P*R*T)/100);
       System.out.println("simple interset:"+si);
        }


    }
}
