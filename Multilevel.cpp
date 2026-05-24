#include<iostream>
using namespace std;

class Base
{
    public:
        int i, j;

        // Constructor
        Base()
        {
            cout << "Inside Base Constructor\n";
            i = 0;
            j = 0;
        }

        // Destructor
        ~Base()
        {
            cout << "Inside Base Destructor\n";
        }

        void fun()
        {
            cout << "Inside Base Fun\n";
        }
};

class Derived : public Base
{
    public:
        int x;

        // Constructor
        Derived()
        {
            cout << "Inside Derived Constructor\n";
            x = 0;
        }

        // Destructor
        ~Derived()
        {
            cout<<"Inside Derived Destructor\n";
        }

        void gun()
        {
            cout<<"Inside Gun of Derived\n";
        }
};

class DerivedX : public Derived
{
    public:
        int y;

        DerivedX()
        {
            cout<<"Inside Derivedx Constructor\n";
            y = 0;
        }

        ~DerivedX()
        {
            cout<<"Inside Derivedx destructor\n";
        }

        void sun()
        {
            cout <<"Inside Derivedx sun\n";
        }
};

int main()
{
    cout << "Inside main\n";

    DerivedX dobj; // local variable

    cout<<"Size of Base class object is : "<<sizeof(Base)<<"\n";         //8
    cout<<"Size of Derived class object is : "<<sizeof(Derived)<<"\n";   //12
    cout<<"Size of DerivedX class object is : "<<sizeof(DerivedX)<<"\n"; //16

    cout << dobj.i << "\n";  // 0
    cout << dobj.j << "\n";  // 0
    cout << dobj.x << "\n";  // 0
    cout << dobj.y << "\n";  // 0

    dobj.fun();
    dobj.gun();
    dobj.sun();

    cout<<"End of main\n";

    return 0;
}