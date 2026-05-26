import java.io.*;

public class BufferedIO_X
{
    public static void main(String A[]) throws IOException // JVM indicates caller 
    {
        BufferedReader bobj = new BufferedReader(new InputStreamReader(System.in)); // 1

        // InputStreamReader iobj = new InputStreamReader(System.in); // 2
        // BufferedReader bobj = new BufferedReader(iobj); 

        System.out.println("Enter your name : ");

        String name = bobj.readLine(); // Checked Exception

        System.out.println("Hello "+name);
    }
}
