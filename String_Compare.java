public class String_Compare
{
    public static void main(String A[])
    { 
        String s1 = "Ganesh";                         // String const pool
        String s2 = new String("Ganesh");   // Heap 

        if(s1 == s2)    // == -> compare operator 
        {
            System.out.println("Strings are equal");
        }
        else
        {
            System.out.println("Strings are not equal");
        }
    }
}
