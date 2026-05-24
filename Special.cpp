#include<iostream>
using namespace std;

class Demo
{
    public:
        int i;    // Characteristics
        float f;  // Characteristics

        Demo()                           // Constructor
        {
            cout<<"Inside Constructor\n";
            i = 0;
            f = 0.0f;
        }

        ~Demo()                         // Destructor (~ - not symbol bitwise operator and ! - logical operator)
        {
            cout<<"Inside Destructor\n";

        }
        
        void fun()                  // Behavior
        {
            cout<<"Inside Fun\n";
        }
};

int main()
{
    cout<<"Inside main\n";
    Demo dobj;  // object creation

    cout<<"\n"<<dobj.i<<"\n"; // 6422356 - Garbage value

    dobj.fun();

    cout<<"End of main\n";
    return 0;
}