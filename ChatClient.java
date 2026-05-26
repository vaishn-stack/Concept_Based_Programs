import java.net.*;
import java.io.*;

public class ChatClient 
{
    public static void main(String[] a) throws Exception
    {
        System.out.println("Client Application is running...");

        Socket sobj = new Socket("localhost",2100);

        System.out.println("Conncetion is successful with server");

        PrintStream pobj = new PrintStream(sobj.getOutputStream());

        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));

        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("------------------------------------------------------"); // Baner
        System.out.println("----------------Marvellous Chat Clent-----------------");
        System.out.println("------------------------------------------------------"); // Baner

        String str1 = null, str2 = null;

        System.out.println("Enter Message for Server : ");

        while(!(str1 = bobj2.readLine()).equals(
            "end"))
        {
            pobj.println(str1);

            str2 = bobj1.readLine();

            System.out.println("Server says : "+str2);

            System.out.println("Enter Message for Server : ");
        }

        sobj.close();

    }
}
 