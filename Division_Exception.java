import java.util.*;

public class Division_Exception

{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int no1 = 0, no2 = 0, Ans = 0;

        System.out.println("Enter first number : ");
        no1 = sobj.nextInt();

        System.out.println("Enter second number : ");
        no2 = sobj.nextInt();

        try
        {
            System.out.println("Inside try Block");
            Ans = no1 / no2;  // exception prone code
        }
        catch(ArithmeticException aobj)
        {
            System.out.println("Inside catch Block");
            System.out.println("Exception occured : "+aobj);
        }

        System.out.println("Division : "+Ans);    
    }   
}
