
public class XOR {
    public static void main(String[] args) {

        int[][] sbox = {
            {0, 1, 2, 3},
            {1, 0, 3, 2},
            {2, 3, 0, 1},
            {3, 2, 1, 0}
        };

        System.out.println("Input\tOutput\tXOR");

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {

                int input = i * 4 + j;
                int output = sbox[i][j];
                int result = input ^ output;

                System.out.println(input + "\t" + output + "\t" + result);
            }
        }
    }
}

 



