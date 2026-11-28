
import java.util.Scanner;

public class RSA {
    public static void main(String[] args) {
        int p = 3, q = 11;
        int n = p * q;
        int phi = (p - 1) * (q - 1);

        int e = 3;
        int d = 7;

        Scanner sc = new Scanner(System.in);

        int message;
        System.out.print("Enter message (number less than 33): ");
        message = sc.nextInt();

        int encrypted = 1;
        for (int i = 0; i < e; i++) {
            encrypted = (encrypted * message) % n;
        }

        System.out.println("Encrypted message: " + encrypted);

        int decrypted = 1;
        for (int i = 0; i < d; i++) {
            decrypted = (decrypted * encrypted) % n;
        }

        System.out.println("Decrypted message: " + decrypted);

        sc.close();
    }
}


