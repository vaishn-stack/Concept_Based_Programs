#include<stdio.h>

int main()
{
    // Static memory allocation
    float marks[5];     // 20 bytes (5*4)

    printf("Enter your Marks : \n");

    // Sequence
    scanf("%f",&marks[0]);
    scanf("%f",&marks[1]);
    scanf("%f",&marks[2]);
    scanf("%f",&marks[3]);
    scanf("%f",&marks[4]);

    printf("Entered Marks are : \n");

    // Sequence
    printf("%f\n",marks[0]);
    printf("%f\n",marks[1]);
    printf("%f\n",marks[2]);
    printf("%f\n",marks[3]);
    printf("%f\n",marks[4]);

    return 0;
}