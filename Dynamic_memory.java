import java.util.Scanner;

class Dynamic_memory
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int Size = 0;

        System.out.println("Enter number of elements : ");
        Size = sobj.nextInt();

        // Dyanmic Memory Allocation
        float marks[] = new float[Size];

        // use the memory

        marks = null;
        System.gc();
    }
}