import java.util.*;

public class ArrayIndex_Exception
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int Arr[] = {11,21,51,101,111};

        System.out.println("Enter the index of array : ");
        int Index = sobj.nextInt();

        try
        {
            System.out.println("Inside try block ");
            System.out.println("Element at that index is : "+Arr[Index]);
        }
        catch(ArrayIndexOutOfBoundsException eobj)
        {
            System.out.println("Exception occured :"+eobj);
        }
        System.out.println("End of application");
    }   
}
