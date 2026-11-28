import java.util.Scanner;

public class playfair {
    static char[][] matrix = new char[5][5];

    static String prepareKey(String key) {
        StringBuilder result = new StringBuilder();
        for (char ch : key.toUpperCase().toCharArray()) {
            if (ch == 'J') ch = 'I';
            if (ch >= 'A' && ch <= 'Z' && result.indexOf(String.valueOf(ch)) == -1)
                result.append(ch);
        }
        String alphabet = "ABCDEFGHIKLMNOPQRSTUVWXYZ";
        for (char ch : alphabet.toCharArray())
            if (result.indexOf(String.valueOf(ch)) == -1) result.append(ch);
        return result.toString();
    }

    static void createMatrix(String key) {
        String sequence = prepareKey(key);
        int k = 0;
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                matrix[i][j] = sequence.charAt(k++);
    }

    static int[] findPosition(char ch) {
        if (ch == 'J') ch = 'I';
        for (int i = 0; i < 5; i++)
            for (int j = 0; j < 5; j++)
                if (matrix[i][j] == ch) return new int[]{i, j};
        return new int[]{-1, -1};
    }

    static String decryptPlayfair(String ciphertext) {
        StringBuilder text = new StringBuilder();
        for (char ch : ciphertext.toUpperCase().toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                if (ch == 'J') ch = 'I';
                text.append(ch);
            }
        }
        if (text.length() % 2 != 0) text.append('X');

        StringBuilder plaintext = new StringBuilder();
        for (int i = 0; i < text.length(); i += 2) {
            char a = text.charAt(i), b = text.charAt(i + 1);
            int[] p1 = findPosition(a);
            int[] p2 = findPosition(b);
            int r1 = p1[0], c1 = p1[1], r2 = p2[0], c2 = p2[1];

            if (r1 == r2) {
                plaintext.append(matrix[r1][(c1 + 4) % 5]);
                plaintext.append(matrix[r2][(c2 + 4) % 5]);
            } else if (c1 == c2) {
                plaintext.append(matrix[(r1 + 4) % 5][c1]);
                plaintext.append(matrix[(r2 + 4) % 5][c2]);
            } else {
                plaintext.append(matrix[r1][c2]);
                plaintext.append(matrix[r2][c1]);
            }
        }
        return plaintext.toString();
    }

    static void displayMatrix() {
        System.out.println("Playfair Matrix:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) System.out.print(matrix[i][j] + " ");
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter key: ");
        String key = sc.nextLine();
        System.out.print("Enter ciphertext: ");
        String ciphertext = sc.nextLine();
        createMatrix(key);
        displayMatrix();
        System.out.println("Plaintext: " + decryptPlayfair(ciphertext));
        sc.close();
    }
}
