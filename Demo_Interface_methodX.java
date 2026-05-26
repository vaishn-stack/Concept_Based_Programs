interface Circle
{
    // Characteristics    (public static final)
    float PI = 3.14f;         

    // Behaviors          (public abstract)
    float Area(float Radius);
    
    float Circumference(float Radius);
}

class Marvellous implements Circle
{
    public float Area(float Radius)
    {
        return Circle.PI * Radius * Radius;

        // return 0.0f;
    }
    
    public float Circumference(float Radius)
    {
        return 2 * Circle.PI * Radius;
    }
}

public class Demo_Interface_methodX
{
    public static void main(String A[])
    {
    // Circle cobj = new Circle();  // Abstract  interface object creation not allowed

       Marvellous mobj = new Marvellous();

       float Ret = 0.0f;

       Ret = mobj.Area(10.5f);

       System.out.println("Area is : "+Ret);

       Ret = mobj.Circumference(10.5f);

       System.out.println("Circumference is : "+Ret);
       
    }
}
