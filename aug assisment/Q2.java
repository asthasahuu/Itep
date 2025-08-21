public class Q2{
    public static void main(String[] args) {
        int n = 6; 
        int n1 = 1; 
        int d = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n1; j++) {
                System.out.print("*");
            }
            System.out.println();
            n1 = n1 + d;
            d++;
        }
    }
}
