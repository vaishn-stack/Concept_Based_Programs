class Base
{
    public int i;
    
    public Base(int no)
    {
        System.out.println("Inside Base Constructor");
        this.i = no;
    }

    public void fun()
    {
        System.out.println("Inside Base Fun");
    }
}

class Derived extends Base
{
    public int i;
    
    public Derived()
    {
        super(11);  // Explicit call to base constructor
        System.out.println("Inside Derived Constructor");
        this.i = 21;
    }

    public void gun()
    {
        System.out.println("Inside Gun of Derived");
        System.out.println("Value of i : "+i);
        System.out.println("Value of i from Base : "+super.i);
    }
}

public class Super_Demo_X
{
    public static void main(String A[])
    {
        Derived dobj = new Derived();  
        
        dobj.gun();
    }  
}

//compile - javac Single.java
// run - java single
//compile + run - java single.java