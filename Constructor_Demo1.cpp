#include<iostream>
using namespace std;

// Encapsulation
class Marvellous
{
    // Access Specifier
    public:
        int no1, no2;  // Characteristics :- non-static

    // Default constructor
    Marvellous()
    {
        cout<<"Inside Default Constructor\n";
        no1 = 0;
        no2 = 0;
    }

    // Parameterised constructor
    Marvellous( int a, int b)
    {
        cout<<"Inside Parameterised Constructor\n";
        no1 = a;
        no2 = b;
    }

    // Copy constructor
    Marvellous(Marvellous &ref)
    {
        cout<<"Inside Copy Constructor\n";
        no1 = ref.no1;
        no2 = ref.no2;
    }

    // Destructor
    ~Marvellous()
    {
        cout<<"Inside Destructor\n";
    }
       
};

int main()
{
   cout<<"Inside Main \n";
   Marvellous mobj1;            // Default constructor
   Marvellous mobj2(11,21);     // Parameterised constructor
   Marvellous mobj3(mobj2);     // Copy constructor
   
   cout<<"End of main\n";
   return 0;
} // All  destructors gets called.