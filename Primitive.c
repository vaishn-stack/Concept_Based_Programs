#include<stdio.h>

int main()

{
    char ch = 'A'; // 1 BYTE variable 
    int i = 11; //4 BYTE variable 
    float f = 90.99f; //4 BYTE variable 
    double d = 78.67890; //8 BYTE variable 
    
    printf("R values of all variables\n");
    printf("%c\n",ch);
    printf("%d\n",i);
    printf("%f\n",f);
    printf("%lf\n",d);

    return 0;
}