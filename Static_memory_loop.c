#include<stdio.h>

int main()
{
    // Static memory allocation
    float marks[5];     // 20 bytes (5*4)

    int i = 0; // Loop Counter

    printf("Enter your Marks : \n");

    // Iterations
    //    1      2    3
    for(i = 0; i < 5; i++)
    {
        scanf("%f\n",&marks[i]);  // 4
    }

    printf("Entered Marks are : \n");

   // Iterations
    //    1      2    3
    for(i = 0; i < 5; i++)
    {
        printf("%f\n",marks[i]);  // 4
    }
    return 0;
}