
import java.util.Scanner;

public class exp7 {

    
    static int multiply(int a, int b) {
        int result = 0;

        for (int i = 0; i < 8; i++) {
            if ((b & 1) != 0)
                result ^= a;

            boolean highBit = (a & 0x80) != 0;

            a <<= 1;
            a &= 0xFF;

            if (highBit)
                a ^= 0x1B;

            b >>= 1;
        }

        return result;
    }

    static int binaryToDecimal(String s) {
        int num = 0;

        for (int i = 0; i < 8; i++) {
            num = (num << 1) | (s.charAt(i) - '0');
        }

        return num;
    }

    static void displayBinary(int num) {
        for (int i = 7; i >= 0; i--) {
            System.out.print((num >> i) & 1);
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int generator = 0x03;

        int[] power = new int[256];
        int[] elements = new int[255];

        for (int i = 0; i < 256; i++)
            power[i] = -1;

        int current = 1;

        for (int i = 0; i < 255; i++) {
            elements[i] = current;
            power[current] = i;

            current = multiply(current, generator);
        }

        
        System.out.println("\nALL ELEMENTS OF GF(2^8)");
        System.out.println("Binary Vector\tPower of Generator");

        System.out.println("00000000\t0");

        for (int i = 0; i < 255; i++) {
            displayBinary(elements[i]);

            System.out.println("\t\tAlpha^" + i);
        }

        System.out.println("\nPOWER TABLE OF GENERATOR (Alpha = 00000011)");

        for (int i = 0; i < 255; i++) {
            System.out.printf("Alpha^%-3d = ", i);

            displayBinary(elements[i]);

            System.out.println();
        }

        
        String s1, s2;

        System.out.print("\nEnter first 8-bit binary polynomial: ");
        s1 = sc.next();

        System.out.print("Enter second 8-bit binary polynomial: ");
        s2 = sc.next();
        if (s1.length() != 8 || s2.length() != 8 ||
            !s1.matches("[01]{8}") || !s2.matches("[01]{8}") ) {

            System.out.println("Invalid input! Enter exactly 8 binary bits.");
            sc.close();
            return;
        }

        int a = binaryToDecimal(s1);
        int b = binaryToDecimal(s2);

        int sum = a ^ b;

      
        int product = multiply(a, b);

        System.out.println("\nRESULTS");

        System.out.print("First polynomial: ");
        displayBinary(a);

        System.out.print("\nSecond polynomial: ");
        displayBinary(b);

        System.out.print("\n\nAddition (XOR): ");
        displayBinary(sum);

        System.out.print("\nMultiplication: ");
        displayBinary(product);

        System.out.println();

        sc.close();
    }
}



