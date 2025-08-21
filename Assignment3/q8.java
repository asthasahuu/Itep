import java.util.Scanner;

class q8{
        public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch >= 'a' && ch <= 'z') {
            char upper = (char)(ch - 32);
            System.out.println(" Its uppercase is: " + upper);
        } else {
            System.out.println( " NOT lowercase.");
        }
    }
}

