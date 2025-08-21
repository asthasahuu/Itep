import java.util.Scanner;

public class q23{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the amount: ");
        int amount = sc.nextInt();
        int[] notes = {1000, 500, 100, 50, 20, 10, 5, 2, 1};
    
        for (int i = 0; i < notes.length; i++) {
            int count = amount / notes[i];   
            if (count > 0) {
                System.out.println("Rs. " + notes[i] + " = " + count);
                amount = amount % notes[i];  
            }
        }
    }
}
