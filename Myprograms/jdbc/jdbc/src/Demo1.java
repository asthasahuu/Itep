
import java.sql.*;


//public class Demo1 {
//    public static void main(String[] args) {
//        try{
//            Class.forName("com.mysql.cj.jdbc.Driver");
//            Connection con =  DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
//           Statement st = con.createStatement();
//           String query="Select*from students";
//           ResultSet rs = st.executeQuery(query);
//           
//           while(rs.next()){
//               int id = rs.getInt("id");
//               String name = rs.getString("name");
//               int age = rs.getInt("age");
//               Double marks = rs.getDouble("marks");
//               
//               System.out.println("name:"+name+"id:"+id+"age:"+age+"marks:"+marks);
//               
//           }
//        }catch(ClassNotFoundException | SQLException e){
//            System.out.println("Exception : "+e);
//            
//        }
//    }
//}


public class Demo1 {
    public static void main(String[] args)  {
        try{
            Class.forName( "com.mysql.cj.jdbc.Driver");
            Connection con;
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
           Statement st = con.createStatement();
           String query=String.format("insert into students(name,age,marks)values('%s',%o,%f)","abhi",23,75.8);
          int rs = st.executeUpdate(query);
           
          if(rs>0){
              System.out.println("data inserted sucessfully"); 
          } else{
              System.out.println("data not inserted");
                      }
           
        }catch(ClassNotFoundException | SQLException e){
            System.out.println("Exception : "+e);}
            
        }
    }