#include<iostream>
using namespace std;

class Base
{
    public:
        int i,j;

        void fun()
        {
            cout<<"Inside base fun\n";
        }

        void gun()
        {
            cout<<"Inside base gun\n";
        }

        void sun()
        {
            cout<<"Inside base sun\n";
        }

}; // 8 bytes

class Derived : public Base
{
    public: 
        int x,y;

        void fun()                 // Redefinition
        {
            cout<<"Inside derived fun\n";
        }

        void sun()                // Redefinition
        {
            cout<<"Inside derived sun\n";
        }

        // definition
         void run()                
        {
            cout<<"Inside derived run\n";
        }

};  // 16 bytes

int main()
{
    Base *bp = NULL;

    bp = new Derived();   // upcasting (allowed)

    bp -> fun();    // Base fun
    bp -> gun();    // Base gun
    bp -> sun();    // Base sun
    // bp -> run();    // Derived run (error)

    return 0;
}