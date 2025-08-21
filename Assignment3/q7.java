import java.util.Scanner;

class  q7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (ch >= 'A' && ch <= 'Z') {
            char lower = (char)(ch + 32);
            System.out.println("lowercase is:"  + lower);
        } else {
            System.out.println(ch + " is NOT uppercase.");
        }
    }
}

