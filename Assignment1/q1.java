import java.util.Scanner;

class q1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double sum = 0; 
        int count = 5; 
        System.out.println("Enter 5 numbers:");
        for(int i = 1; i <= count; i++) {
            double num = sc.nextDouble();
            sum += num;
        }
        double average = sum / count;
        System.out.println("The average is: " + average);
        
    }
}
