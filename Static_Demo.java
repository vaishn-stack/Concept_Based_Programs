class Demo {
    public int i;
    public int j;
    public static int k;

    // Static Block
    static {
        System.out.println("Inside Static Block");
        k = 51;
    }

    // Constructor
    public Demo() {
        System.out.println("Inside Constructor");
        this.i = 11;
        this.j = 21;
    }

    // Non-static Method
    public void fun() {
        System.out.println("Inside fun method");
        System.out.println(this.i);
        System.out.println(this.j);
        System.out.println(Demo.k);
    }

    // Static Method
    public static void gun() {
        System.out.println("Inside gun");
        System.out.println(Demo.k);
    }
}

public class Static_Demo {
    public static void main(String[] args) {
        System.out.println("Inside main");

        System.out.println("Value of k : " + Demo.k);
        Demo.gun();

        Demo dobj1 = new Demo();
        Demo dobj2 = new Demo();

        dobj1.fun();
        dobj2.fun();
    }
}