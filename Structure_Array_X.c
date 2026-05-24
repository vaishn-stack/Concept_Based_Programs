#include<stdio.h>

struct Hello
{
    float f;     //4
    int arr[3];  //12
}hobj;           //16

int main()
{
    hobj.f = 10.0f;

    hobj.arr[0] = 11;
    hobj.arr[1] = 21;
    hobj.arr[2] = 51;

    printf("%f\n",hobj.f);  //10.0

    printf("%d\t%d\t%d\n",hobj.arr[0],hobj.arr[1],hobj.arr[2]);   //11,21,51
    return 0;
}