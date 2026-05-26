public class Main_Thread
{
    public static void main(String A[])
    {
        System.out.println("Inside main method");

        Thread tobj = Thread.currentThread(); // currently tu kon ahes

        String name = tobj.getName(); // tuz nav ky

        System.out.println("Name of current thread : "+name);
    }
}