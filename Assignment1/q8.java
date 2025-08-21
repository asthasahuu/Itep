
import java.util.Scanner;
public class q8 {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the principle");
    double p = sc.nextDouble();
    System.out.println("Enter the rate");
    double r = sc.nextDouble();
    System.out.println("Enter the time");
    double t= sc.nextDouble() ;
    double amount = p*Math.pow((1+r/100),t);
     double ci=amount -p;

    System.out.println("Compound Interest: " + ci);
     System.out.println("Total Amount: " + amount);

}    
  }  
