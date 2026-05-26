class Base
{
    public int i;
    public int j;
    
    public Base()
    {
        System.out.println("Inside Base Constructor");
        this.i = 0;
        this.j = 0;
    }

    protected void finalize()
    {
        System.out.println("Inside Finalize method of Base");
    }

    public void fun()
    {
        System.out.println("Inside Base Fun");
    }

}

class Derived extends Base
{
    public int x;
    
    public Derived()
    {
        System.out.println("Inside Derived Constructor");
        this.x = 0;
    }

    protected void finalize()
    {
        System.out.println("Inside Finalize method of Derived");
    }

    public void gun()
    {
        System.out.println("Inside Gun of Derived");
    }
}

public class Single_GC
{
    public static void main(String A[])
    {
        System.out.println("Inside Main");

        Derived dobj = new Derived();

        System.out.println(dobj.i);
        System.out.println(dobj.j);
        System.out.println(dobj.x);

        dobj.fun();
        dobj.gun();

        dobj = null;   // reference count is 0

        System.gc();   // gc - garbage collection

        System.out.println("End of main");

    }  
}

//compile - javac Single.java
// run - java single
//compile + run - java single.java