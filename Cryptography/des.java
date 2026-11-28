
import java.util.Scanner;

public class des {

    static int[] PC1 = {
        57,49,41,33,25,17,9,1,58,50,42,34,26,18,
        10,2,59,51,43,35,27,19,11,3,60,52,44,36,
        63,55,47,39,31,23,15,7,62,54,46,38,30,22,
        14,6,61,53,45,37,29,21,13,5,28,20,12,4
    };

    static int[] PC2 = {
        14,17,11,24,1,5,3,28,15,6,21,10,
        23,19,12,4,26,8,16,7,27,20,13,2,
        41,52,31,37,47,55,30,40,51,45,33,48,
        44,49,39,56,34,53,46,42,50,36,29,32
    };

    static int[] shifts = {
        1,1,2,2,2,2,2,2,
        1,2,2,2,2,2,2,1
    };

    
    static String hexToBinary(String hex) {
        String bin = "";

        for (char c : hex.toUpperCase().toCharArray()) {
            switch (c) {
                case '0': bin += "0000"; break;
                case '1': bin += "0001"; break;
                case '2': bin += "0010"; break;
                case '3': bin += "0011"; break;
                case '4': bin += "0100"; break;
                case '5': bin += "0101"; break;
                case '6': bin += "0110"; break;
                case '7': bin += "0111"; break;
                case '8': bin += "1000"; break;
                case '9': bin += "1001"; break;
                case 'A': bin += "1010"; break;
                case 'B': bin += "1011"; break;
                case 'C': bin += "1100"; break;
                case 'D': bin += "1101"; break;
                case 'E': bin += "1110"; break;
                case 'F': bin += "1111"; break;
            }
        }

        return bin;
    }

    static String permute(String input, int[] table, int size) {
        String output = "";

        for (int i = 0; i < size; i++) {
            output += input.charAt(table[i] - 1);
        }

        return output;
    }

    // Circular left shift
    static String leftShift(String s, int n) {
        return s.substring(n) + s.substring(0, n);
    }

    // 4-bit binary to hexadecimal
    static char binToHex(String b) {
        int value = Integer.parseInt(b, 2);

        if (value < 10)
            return (char) ('0' + value);

        return (char) ('A' + (value - 10));
    }

    
    static String binaryToHex(String bin) {
        String hex = "";

        for (int i = 0; i < bin.length(); i += 4) {
            hex += binToHex(bin.substring(i, i + 4));
        }

        return hex;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String key;

        System.out.print("Enter 64-bit key in Hex: ");
        key = sc.next();

        String binaryKey = hexToBinary(key);

        if (binaryKey.length() != 64) {
            System.out.println("Invalid key! Enter 16 hexadecimal digits.");
            sc.close();
            return;
        }

        String permutedKey = permute(binaryKey, PC1, 56);

        String C = permutedKey.substring(0, 28);
        String D = permutedKey.substring(28, 56);

        System.out.println("\n16 DES Round Keys:");

        for (int i = 0; i < 16; i++) {

            C = leftShift(C, shifts[i]);
            D = leftShift(D, shifts[i]);

            String CD = C + D;

            String roundKey = permute(CD, PC2, 48);

            System.out.println("K" + (i + 1) + " = "
                    + binaryToHex(roundKey));
        }

        sc.close();
    }
}



