abstract class Demo
{
    public int i,j;

    public int add(int a, int b)  // Concrete method
    {
        return a + b;
    }

     public abstract int sub(int a, int b);  
}

class Hello extends Demo
{
   
}

public class abstract_demoX
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();
    }
}
