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

        
        virtual void gun()             // virtual is a keyword
        {
            cout<<"Inside base gun\n";
        }

        virtual void sun()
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
        virtual void run()                
        {
            cout<<"Inside derived run\n";
        }

};  // 16 bytes

int main()
{
    Base *bp = new Derived();   // Upcasting in dynamic allocation

    bp -> fun();  // Base fun
    bp -> gun();  // Base gun
    bp -> sun();  // Derived sun
    // bp -> run();  // Error

    return 0;
}