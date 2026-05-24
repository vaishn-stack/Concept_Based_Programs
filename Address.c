#include<stdio.h>

int main()

{
    char ch = 'A'; // 1 BYTE variable 
    int i = 11; //4 BYTE variable 
    float f = 90.99f; //4 BYTE variable 
    double d = 78.67890; //8 BYTE variable 
    
    printf("L values of all variables\n");
    printf("%u\n",&ch);
    printf("%u\n",&i);
    printf("%u\n",&f);
    printf("%u\n",&d);

    return 0;
}