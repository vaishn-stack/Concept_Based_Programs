#include<iostream>
using namespace std;

int main()
{
    int Size = 0;
    float *marks = NULL;
    int i = 0; // Loop Counter

    cout<<"Enter number of elements : \n";
    cin>>Size;

    // Dynamic memory allocation - allocate the memory
    marks = new float[Size];

    //float marks[5];     // 20 bytes (5*4)

    // use the memory
    cout<<"Enter your Marks : \n";

    // Iterations
    //    1      2    3
    for(i = 0; i < Size; i++)
    {
        cin>>marks[i];  // 4
    }

    cout<<"Entered Marks are : \n";

   // Iterations
    //    1      2    3
    for(i = 0; i < Size; i++)
    {
        cout<<marks[i]<<"\n";  // 4
    }

    // free the memory
    delete[] marks;

    return 0;
}