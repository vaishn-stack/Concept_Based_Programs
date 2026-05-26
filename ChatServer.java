import java.net.*;   // serversocket and socket
import java.io.*;    // BufferedReader

public class ChatServer 
{
    public static void main(String[] a) throws Exception
    {
        System.out.println("Server Application is running...");

        ServerSocket ssobj = new ServerSocket(2100);

        System.out.println("Server is waiting at port 2100");

        Socket sobj = ssobj.accept();

        System.out.println("Client request gets accepted successfully");

        PrintStream pobj = new PrintStream(sobj.getOutputStream());

        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));

        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("------------------------------------------------------"); // Baner
        System.out.println("----------------Marvellous Chat Server----------------");
        System.out.println("------------------------------------------------------"); // Baner

        String str1 = null, str2 = null;

        while((str1 = bobj1.readLine()) != null)
        {
            System.out.println("Client says : "+str1);
            System.out.println("Enter Message on Client : ");

            str2 = bobj2.readLine();

            pobj.println(str2);
        }

        sobj.close();
        ssobj.close();

    }
}
