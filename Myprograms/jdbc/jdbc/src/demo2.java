
import java.sql.*;

//Retrive data by prepared statemtn
/*public class demo2{
    public static void main(String[] args)  {
        try{
            Class.forName( "com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
           String query=("insert into students(name,age,marks)values(?,?,?)");
           
          PreparedStatement ps =con.prepareStatement(query);
           ps.setString(1,"navi");
           ps.setInt(2,20);
           ps.setDouble(3,85.5);
           
          int i= ps.executeUpdate(query);
           
          if(i>0){
              System.out.println("data inserted sucessfully"); 
          } else{
              System.out.println("data not inserted");
                      }
           
        }catch(ClassNotFoundException | SQLException e){
            System.out.println("Exception : "+e);}
            
        }
    }*/

//retrieve data by prepared statement 

public class demo2{
    public static void main(String[] args)  {
        try{
            Class.forName( "com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root");
           String query=("select*from students where id =?");
            
           PreparedStatement ps = con.prepareStatement(query);
           ps.setInt(1, 102);
     
         ResultSet rs = ps.executeQuery();
           
     if(rs.next()){
           double marks = rs.getDouble("marks");
           System.out.println("marks:"+marks);
       }
       else{
               System.out.println("marks not found");
               }
           
        }catch(ClassNotFoundException | SQLException e){
            System.out.println("Exception : "+e);}
            
        }
    }
