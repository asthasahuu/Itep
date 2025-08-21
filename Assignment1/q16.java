import java.util.Scanner;
 class q16{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            System.out.println(" lowercase Letter");
        } else {
            System.out.println("Not lowercase Letter");
        }
    }
}

