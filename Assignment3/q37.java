import java.util.Scanner;

public class q37 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter last month units: ");
        int last = sc.nextInt();
        System.out.print("Enter current month units: ");
        int current = sc.nextInt();
        int units = current-last;
        int bill = 0;
        if (units <= 100) {
            bill = units*2;
        } else if (units <= 200) {
            bill = (100*2) + (units-100)*3;
        } else if (units <= 300) {
            bill = (100*2)+(100*3)+(units-200)*4;
        } else {
            bill=(100*2) +(100*3) + (100*4) + (units-300)*5;
        }
        System.out.println("Total units consumed: " + units);
        System.out.println("Bill Amount:  " + bill);
    }
}
