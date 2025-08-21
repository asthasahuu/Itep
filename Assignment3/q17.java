import java.util.Scanner;

class q17{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        if (((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z') || 
              (ch >= '0' && ch <= '9'))){
            System.out.println(ch + "is NOT a Special Symbol.");
        } else {
            System.out.println(ch + "its a special symbol");
        }
    }
}
