import java.util.Scanner;

class q19{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your nationality (I/i): ");
        char nationality = sc.next().charAt(0);

        if (nationality=='I' || nationality=='i') {
         
            System.out.print("Enter your age: ");
            int age = sc.nextInt();

            if (age>=18) {
                System.out.println("You are eligible to vote");
            } else {
                System.out.println("You are NOT eligible to vote ");
            }
        } else {
            System.out.println("You are NOT Indian");
        }
    }
}

