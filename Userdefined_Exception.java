import java.util.*;

class AgeInvalid extends Exception
{
    public AgeInvalid(String str)
    {
        super(str);
    }
}
public class Userdefined_Exception 
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        System.out.println("Enter your age : ");
        int age = sobj.nextInt();

        try
        {
            if(age < 18)
            {
                throw new AgeInvalid("you are under age");
            }
            else
            {
                System.out.println("you can attend the session");
            }
        }
        catch(AgeInvalid a)
        {
            System.out.println("Inside Catch : "+a);
        }

    }
    
}
