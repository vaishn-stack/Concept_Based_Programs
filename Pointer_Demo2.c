#include<stdio.h>

int main()

{
    char ch = 'A';       //1 BYTE variable 
    char *cptr = &ch;

    int i = 11;          //4 BYTE variable 
    int *iptr = &i;

    float f = 90.99f;    //4 BYTE variable 
    float *fptr = &f;

    double d = 78.67890; //8 BYTE variable 
    double *dptr = &d;

    printf("%c\n",*cptr);
    printf("%d\n",*iptr);
    printf("%f\n",*fptr);
    printf("%lf\n",*dptr);

    return 0;
}

//command->  gcc Sizeof.c -o Myexe -w(for hiding the warning)