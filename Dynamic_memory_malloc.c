#include<stdio.h>
#include<stdlib.h>

int main()
{
    int Size = 0;
    float *marks = NULL;
    int i = 0; // Loop Counter

    printf("Enter number of elements : \n");
    scanf("%d",&Size);

    // Dynamic memory allocation - allocate the memory
    marks = (float *)malloc(Size * sizeof(float));

    //float marks[5];     // 20 bytes (5*4)

    // use the memory
    printf("Enter your Marks : \n");

    // Iterations
    //    1      2    3
    for(i = 0; i < Size; i++)
    {
        scanf("%f",&marks[i]);  // 4
    }

    printf("Entered Marks are : \n");

   // Iterations
    //    1      2    3
    for(i = 0; i < Size; i++)
    {
        printf("%f\n",marks[i]);  // 4
    }

    // free the memory
    free(marks);

    return 0;
}