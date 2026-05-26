import java.util.Scanner;

class Dynamic_memoryIo
{
    public static void main(String A[])
    {
        Scanner sobj = new Scanner(System.in);

        int Size = 0;
        int i = 0;

        System.out.println("Enter number of elements : ");
        Size = sobj.nextInt();

        // Dyanmic Memory Allocation
        float marks[] = new float[Size];

        // use the memory
        System.out.println("Enter Your Marks : ");

        for (i = 0; i < Size; i++) 
        {
            marks[i] = sobj.nextFloat();
        }

        System.out.println("Enetered Marks are : ");

        for (i = 0; i < Size; i++) 
        {
            System.out.println(marks[i]);
        }

        marks = null;
        System.gc();
    }
}