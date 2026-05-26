// user-defined package import

import PPA.Marvellous;
import PPA.InfoSystems;
import PPA.LB.Pune;

public class Client 
{
    public static void main(String A[])
    {
        Marvellous mobj = new Marvellous();

        InfoSystems iobj = new InfoSystems();

        Pune pobj = new Pune();

        System.out.println("Inside Main of Client");

        mobj.fun();
        iobj.gun();
        pobj.sun();
    }
}

// client run hot nasel teva :- java -cp . Client.java 
// cp means class path