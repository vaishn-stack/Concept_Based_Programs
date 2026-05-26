import java.sql.*;

public class MarvellousJDBC_C {
    public static void main(String[] a)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/PPA54","root","");

            String query = "INSERT INTO student(rno,name,city,marks) VALUES (?,?,?,?)";

            PreparedStatement pstmt = con.prepareStatement(query);

       
            pstmt.setInt(1, 5);
            pstmt.setString(2, "Rohit");
            pstmt.setString(3, "Pune");
            pstmt.setInt(4, 92);

            int count = pstmt.executeUpdate();   

            System.out.println(count + " record inserted successfully!");

            pstmt.close();
            con.close();

        } catch (Exception e)
        {
            System.out.println("Exception occured : "+e);
        }
    }
}