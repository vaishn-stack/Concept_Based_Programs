interface Circle
{
    // Characteristics
    float PI = 3.14f;         // public static final

}

public class Demo_Interface 
{
    public static void main(String A[])
    {
        System.out.println(Circle.PI);

        //Circle.PI = 7.12f;     // Error due to final
    }
}
