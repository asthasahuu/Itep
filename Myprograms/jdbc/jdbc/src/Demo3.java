//by batch processing

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Demo3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "root");
            Statement st = con.createStatement();
            while (true) {

                System.out.println("Enter name:");
                String name = sc.nextLine();

                System.out.println("Enter age:");
                int age = sc.nextInt();
                System.out.println("Enter marks:");
                double marks = sc.nextDouble();

                System.out.println("Do you want more data(Y/N):");
                String choice = sc.next();
                String query = String.format("insert into Students('%s',%d,%f)", name, age, marks);
                st.addBatch(query);

                if (choice.toUpperCase().equals("N")) {
                    break;
                }

            }
            int[] arr = st.executeBatch();
            
            for(int i =0; i<arr.length;i++){
                if(arr[i]==0);
                System.out.println("query"+i+"not exceuted");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Exception : " + e);
        }

    }
}


//by prepared statement

/*public class Demo3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb", "root", "root");
String query = "insert into students(name,age,marks)values(?,?,?)";
            PreparedStatement st = con.prepareStatement(query);
            while (true) {

                System.out.println("Enter name:");
                String name = sc.nextLine();

                System.out.println("Enter age:");
                int age = sc.nextInt();
                System.out.println("Enter marks:");
                double marks = sc.nextDouble();

                System.out.println("Do you want more data(Y/N):");
                String choice = sc.next();
             st.setString(1,name);
             st.setInt(2,age);
            st.setdouble(3,marks);




                if (choice.toUpperCase().equals("N")) {
                    break;
                }

            }
            int[] arr = st.executeBatch();
            
            for(int i =0; i<arr.length;i++){
                if(arr[i]==0);
                System.out.println("query"+i+"not exceuted");
            }

        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Exception : " + e);
        }

    }
}
*/