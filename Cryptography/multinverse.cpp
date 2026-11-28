#include <iostream>
using namespace std;

int MI(int a, int b)
{
    for (int i = 1; i < b; i++)
    {
        if ((a * i) % b == 1)
        {
            return i;
        }
    }

    return -1;  // No multiplicative inverse exists
}

int main()
{
    int a, b;

    cout << "Enter a and b: ";
    cin >> a >> b;

    int inverse = MI(a, b);

    if (inverse == -1)
        cout << "Multiplicative inverse does not exist.";
    else
        cout << "Multiplicative inverse = " << inverse;

    return 0;
}
