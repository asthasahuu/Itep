import java.util.Scanner;

 class q39 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of x: ");
        int x = sc.nextInt();
        System.out.print("Enter value of y: ");
        int y = sc.nextInt();

        int ya = x - 2 + 3 * x - 7;
        System.out.println("y= " +ya);
        x = 5; 
        int yb = x++ + ++x;
        System.out.println("b) x = " + x + ", y = " + yb);

        x = 5; y = 3; 
        int zc = x++ - --y - --x + x++;
        System.out.println("c) x = " + x + ", y = " + y + ", z = " + zc);
    }
}
