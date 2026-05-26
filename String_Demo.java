public class String_Demo 
{
    public static void main(String A[])
    { 
        String s1 = "Hello";                          // String const pool
        String s2 = new String("Ganesh");   // Heap 

        System.out.println(s1);
        System.out.println(s2);

        System.out.println(s1.length());
        System.out.println(s2.length());
    }
}
