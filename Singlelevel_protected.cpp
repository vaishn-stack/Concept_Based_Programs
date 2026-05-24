#include<iostream>
using namespace std;

class Base
{
    protected:
        int i, j;

        // Constructor
    public:
        Base()
        {
            cout << "Inside Base Constructor\n";
            i = 0;
            j = 0;
        }

        // Destructor
    public:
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
            cout << "Inside Derived Destructor\n";
        }

        void gun()
        {
            cout << "Inside Gun of Derived\n";
        }
};

int main()
{
    cout << "Inside main\n";

    Derived dobj;

    cout<<"Size of Base class object is : "<<sizeof(Base)<<"\n";       //8
    cout<<"Size of Derived class object is : "<<sizeof(Derived)<<"\n"; //12

    //cout << dobj.i << "\n";  // Error
    //cout << dobj.j << "\n";  // Error
    cout << dobj.x << "\n";  // 0

    cout<<"End of main\n";

    return 0;
}