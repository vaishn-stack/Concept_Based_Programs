#include<iostream>
using namespace std;

class Demo
{
    public:
        int i;    // Characteristics
        float f;  // Characteristics

        void fun()                  // Behavior
        {
            cout<<"Inside Fun\n";
        }
};

int main()
{
    Demo dobj;

    cout<<dobj.i<<"\n"; // 6422356 - Garbage value

    dobj.fun(); // inside fun

    return 0;
}