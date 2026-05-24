#include<stdio.h>

int main()

{
    char ch = 'A'; // 1 BYTE variable 
    int i = 11; //4 BYTE variable 
    float f = 90.99f; //4 BYTE variable 
    double d = 78.67890; //8 BYTE variable 
    
    printf("Size of all variables:\n");
    printf("%lu\n",sizeof(ch)); // 1
    printf("%lu\n",sizeof(i));  // 4
    printf("%lu\n",sizeof(f));  // 4
    printf("%lu\n",sizeof(d));  // 8

    return 0;
}

//command->  gcc Sizeof.c -o Myexe -w(for hiding the warning)