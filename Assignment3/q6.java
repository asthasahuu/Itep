import java.util.Scanner;

class q6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);
        int ascii = (int) ch;  
        if (ascii == 36) {
            System.out.println("You entered $ symbol.");
        } else if (ascii == 64) {
            System.out.println("You entered @ symbol.");
        } else {
            System.out.println("You entered some other character: " + ch);
        }
    }
}
