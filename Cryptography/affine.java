
import java.util.Scanner;

public class affine {
    static int gcd(int a, int b) {
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        return Math.abs(a);
    }

    static int modInverse(int a, int m) {
        for (int x = 1; x < m; x++)
            if ((a * x) % m == 1) return x;
        return -1;
    }

    static char encryptChar(char ch, int a, int b) {
        if (Character.isUpperCase(ch)) {
            int P = ch - 'A';
            return (char)((a * P + b) % 26 + 'A');
        }
        if (Character.isLowerCase(ch)) {
            int P = ch - 'a';
            return (char)((a * P + b) % 26 + 'a');
        }
        return ch;
    }

    static char decryptChar(char ch, int a, int b) {
        int inverse = modInverse(a, 26);
        if (Character.isUpperCase(ch)) {
            int C = ch - 'A';
            int P = (inverse * (C - b + 26)) % 26;
            return (char)(P + 'A');
        }
        if (Character.isLowerCase(ch)) {
            int C = ch - 'a';
            int P = (inverse * (C - b + 26)) % 26;
            return (char)(P + 'a');
        }
        return ch;
    }

    static String encrypt(String text, int a, int b) {
        StringBuilder out = new StringBuilder();
        for (char ch : text.toCharArray()) out.append(encryptChar(ch, a, b));
        return out.toString();
    }

    static String decrypt(String text, int a, int b) {
        StringBuilder out = new StringBuilder();
        for (char ch : text.toCharArray()) out.append(decryptChar(ch, a, b));
        return out.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter message: ");
        String message = sc.nextLine();
        System.out.print("Enter key a: ");
        int a = sc.nextInt();
        System.out.print("Enter key b: ");
        int b = sc.nextInt();

        if (gcd(a, 26) != 1) {
            System.out.println("Invalid key: gcd(a,26) must be 1.");
            sc.close();
            return;
        }

        String ciphertext = encrypt(message, a, b);
        System.out.println("Ciphertext: " + ciphertext);
        System.out.println("Decrypted text: " + decrypt(ciphertext, a, b));
        sc.close();
    }
}




