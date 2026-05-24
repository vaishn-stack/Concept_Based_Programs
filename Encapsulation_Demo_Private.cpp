#include<iostream>
using namespace std;

// Encapsulation
class Marvellous
{
    // Access Specifier (by default private)
        int no1, no2;  // Characteristics :- non-static

        void fun()                         // Behavior
        {
            cout<<"Inside Fun\n";
        }

        void gun()                         // Behavior
        {
            cout<<"Inside Gun\n";
        }
};

int main()
{
    // Object Creation (Instance of a class) 
    Marvellous mobj1;
    Marvellous mobj2;

    cout<<sizeof(mobj1)<<"\n";  //8

    cout<<mobj1.no1<<"\n";      // Garbage value

    mobj1.fun();
    mobj2.fun();

      mobj1.gun();
      
    return 0;
}