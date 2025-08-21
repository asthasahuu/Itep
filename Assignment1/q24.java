import java.util.Scanner;

public class q24 {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter no. 1");
        int a = sc.nextInt();
        System.out.println("Enter no. 2");
        int b = sc.nextInt();

        if(a==b){
        System.out.println("both are equal");}
        else if(a>b){
        System.out.println("a is greater"+a);
        }else{
            System.out.println("b is greater"+b);
        }

    }
}