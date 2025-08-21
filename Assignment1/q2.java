import java.util.Scanner;
class q2{
public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
   System.out.println("enter the principle:");
   int p=sc.nextInt(); 
   System.out.println("enter the rate:");
   double r=sc.nextInt(); 
   System.out.println("enter the time:");
   double t=sc.nextInt(); 
   double si=(p*r*t)/100;
   System.out.println("Simple interst:"+si);

}

}