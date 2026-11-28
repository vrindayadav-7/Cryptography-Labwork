
#include <iostream>
using namespace std;

int main() {
    double x, y;

    cout << "Enter two numbers: ";
    cin >> x >> y;

      int a = (x * 10);
    int b = (y * 10);

    while (b != 0) {
        int r = a % b;
        a = b;
        b = r;
    }

    cout << "GCD = " << a/10.0;

    return 0;
}



