public class String_CompareX
{
    public static void main(String A[])
    { 
        String s1 = "Ganesh";                         // String const pool
        String s2 = new String("Ganesh");   // Heap 

        if(s1.equals(s2))    // .equals -> actual data can be comapre to original data
        {
            System.out.println("Strings are equal");
        }
        else
        {
            System.out.println("Strings are not equal");
        }
    }
}
