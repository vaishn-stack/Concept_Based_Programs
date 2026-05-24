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
    cout<<sizeof(Base)<<"\n";    // 8
    cout<<sizeof(Derived)<<"\n"; // 16

    return 0;
}