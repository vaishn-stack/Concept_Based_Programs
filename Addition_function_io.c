#include<stdio.h>
//user kadun ghenar input/ output
int addition(int no1, int no2)
{
    int ans = 0;
    ans = no1 + no2;
    return ans;
}

int main()
{
    int ret = 0, A = 0, B = 0;

    printf("Enter First Number : \n");
    scanf("%d",&A);

    printf("Enter Second Number : \n");
    scanf("%d",&B);

    ret = addition(A,B);

    printf("Addition is : %d \n",ret);
   
    return 0;
}