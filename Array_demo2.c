#include<stdio.h>

int main()

{
    int arr[4] = {10,20,30,40}; //member initialisation list with size
    int brr[] = {10,20,30,40}; //member initialisation list without size
    int crr[4]; //member by member initialisation list with size

    crr[0] = 10;
    crr[1] = 20;
    crr[2] = 30;
    crr[3] = 40;

    printf("%d\n",arr[0]);
    printf("%d\n",brr[0]);
    printf("%d\n",crr[0]);

    return 0;
}

//command->  gcc Sizeof.c -o Myexe -w(for hiding the warning)