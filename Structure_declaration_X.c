#include<stdio.h>

//Declaration
struct Demo
{
    int i;   //4
    char ch; //1 Generates padding
    float f; //4
             //Total 12
};

int main()
{
    struct Demo dobj;

    printf("%d\n",sizeof(dobj)); //12

    return 0;
}