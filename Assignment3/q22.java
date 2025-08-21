import java.util.Scanner;

class q22{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Are you renting a car? (Y/N): ");
        char rent = sc.next().charAt(0);
        if (rent == 'Y' || rent == 'y') {
            System.out.print("Enter C for Compact or F for Full-size: ");
            char carType = sc.next().charAt(0);
            double price = 0;
            if (carType == 'C' || carType == 'c') {
                System.out.println("You selected Compact car.");
                price = 456.56;
            } else if (carType == 'F' || carType == 'f') {
                System.out.println("You selected Full-size car.");
                price = 460.50;
            } else {
                System.out.println("Invalid car type selected!");
            }
            System.out.print("Do you have a coupon? (Y/N): ");
            char coupon = sc.next().charAt(0);
            if (coupon == 'Y' || coupon == 'y') {
                price = price - (price * 0.07);  
            }
            System.out.println("Final Price = " + price);
        } else {
            System.out.println("You are not renting a car.");
        }
    }
}

