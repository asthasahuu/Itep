class Calculator {
    int add(int a, int b) {
        System.out.println("Adding two integers...");
        return a + b;
    }
    double add(double a, double b) {
        System.out.println("Adding two double values...");
        return a + b;
    }
    String add(String a, String b) {
        System.out.println("Concatenating two strings...");
        return a + b;
    }
}
public class MethodOverloading {
    public static void main(String[] args) {
        Calculator calc = new Calculator();
         calc.add(10, 20);
         calc.add(5.5, 6.7);
        calc.add("Astha","Sahu");
    }
}
