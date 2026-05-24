#include<iostream>
using namespace std;

class Base
{
    public:
        int i,j;

        int add(int a, int b)     // 1000
        {
            return a + b;
        }

        virtual int sub(int a, int b) = 0;
};

class Derived : public Base
{
    public:
        int x,y;

        int mult(int a, int b)    // 2000
        {
            return a * b;
        }

        int sub(int a, int b) override    // 3000
        {
            return a - b;
        }
};

int main()
{
    Derived dobj;

    cout << "Addition: " << dobj.add(10,20)<<"\n";
    cout << "Subtraction: " << dobj.sub(20,5) << "\n";
    cout << "Multiplication: " << dobj.mult(3,40) << "\n";

    return 0;
}