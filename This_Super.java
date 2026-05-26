class Base
{
    public int i;
    public int j;
    
    public Base()
    {
        System.out.println("Inside Base Constructor");
        this.i = 11;
        this.j = 21;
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
        this.x = 51;
    }

    public void gun()
    {
        System.out.println("Inside Gun of Derived");
        System.out.println("Value of i : "+super.i);
        System.out.println("Value of j : "+super.j);
        System.out.println("Value of x : "+this.x);


    }
}

public class This_Super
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