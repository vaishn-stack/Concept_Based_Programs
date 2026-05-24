#include<stdio.h>

int main()
{
    // Static memory allocation
    float marks[5];     // 20 bytes (5*4)

    printf("Enter your Marks : \n");

    // Sequence
    scanf("%f,&marks[0]");
    scanf("%f,&marks[1]");
    scanf("%f,&marks[2]");
    scanf("%f,&marks[3]");
    scanf("%f,&marks[4]");

    return 0;
}