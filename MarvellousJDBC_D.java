import java.sql.*;

public class MarvellousJDBC_D{
    public static void main(String[] a)
    {
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/PPA54","root","");

            String deleteQuery = "Delete from student where rno=?";

            PreparedStatement pstmt = con.prepareStatement(deleteQuery);

            pstmt.setInt(1, 5);        // rno

            int count = pstmt.executeUpdate();   

            System.out.println(count + " record deleted successfully!");

            pstmt.close();
            con.close();

        } catch (Exception e)
        {
            System.out.println("Exception occured : "+e);
        }
    }
}