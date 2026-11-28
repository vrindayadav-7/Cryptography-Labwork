
public class GF23 {
    static final int POLY = 0b1011; // x^3 + x + 1

    static int gfAdd(int a, int b) {
        return a ^ b;
    }

    static int gfMultiply(int a, int b) {
        int result = 0;
        while (b > 0) {
            if ((b & 1) != 0) result ^= a;
            b >>= 1;
            a <<= 1;
        }
        for (int i = 6; i >= 3; i--) {
            if ((result & (1 << i)) != 0)
                result ^= POLY << (i - 3);
        }
        return result;
    }

    static void printAdditionTable() {
        System.out.println("\nAddition Table of GF(2^3)\n");
        System.out.print("    ");
        for (int i = 0; i < 8; i++) System.out.printf("%3d", i);
        System.out.println();
        for (int i = 0; i < 8; i++) {
            System.out.printf("%3d ", i);
            for (int j = 0; j < 8; j++) System.out.printf("%3d", gfAdd(i, j));
            System.out.println();
        }
    }

    static void printMultiplicationTable() {
        System.out.println("\nMultiplication Table of GF(2^3)\n");
        System.out.print("    ");
        for (int i = 0; i < 8; i++) System.out.printf("%3d", i);
        System.out.println();
        for (int i = 0; i < 8; i++) {
            System.out.printf("%3d ", i);
            for (int j = 0; j < 8; j++) System.out.printf("%3d", gfMultiply(i, j));
            System.out.println();
        }
    }

    public static void main(String[] args) {
        System.out.println("GF(2^3) using x^3 + x + 1\n");
        System.out.println("Field Elements:");
        System.out.println("0 = 000 = 0");
        System.out.println("1 = 001 = 1");
        System.out.println("2 = 010 = x");
        System.out.println("3 = 011 = x + 1");
        System.out.println("4 = 100 = x^2");
        System.out.println("5 = 101 = x^2 + 1");
        System.out.println("6 = 110 = x^2 + x");
        System.out.println("7 = 111 = x^2 + x + 1");
        printAdditionTable();
        printMultiplicationTable();
    }
}





