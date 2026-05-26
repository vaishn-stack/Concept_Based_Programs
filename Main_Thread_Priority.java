public class Main_Thread_Priority
{
    public static void main(String A[])
    {
        System.out.println("Inside main method");

        Thread tobj = Thread.currentThread(); // currently tu kon ahes

        String name = tobj.getName(); // tuz nav ky

        System.out.println("Name of current thread : "+name);

        System.out.println("Priority of thread is : "+tobj.getPriority());
    }
}