import java.sql.*;

public class MarvellousJDBC_U {
    public static void main(String[] a)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/PPA54","root","");

            String updateQuery = "Update student SET name=?, city=?, marks =? where rno=?";

            PreparedStatement pstmt = con.prepareStatement(updateQuery);

       
           pstmt.setString(1, "Vaidehi"); // name
pstmt.setString(2, "Pune");    // city
pstmt.setInt(3, 95);           // marks
pstmt.setInt(4, 5);            // rno

            int count = pstmt.executeUpdate();   

            System.out.println(count + " record updated successfully!");

            pstmt.close();
            con.close();

        } catch (Exception e)
        {
            System.out.println("Exception occured : "+e);
        }
    }
}