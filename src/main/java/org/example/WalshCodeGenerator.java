package org.example;

import lombok.AllArgsConstructor;

import java.util.Arrays;

@AllArgsConstructor
public class WalshCodeGenerator {
    private final int codeLength;

    public int[][] generateCodes(int numberOfCodes) {
        int[][] walsh = new int[numberOfCodes][codeLength];

        int[][] hadamard = {{1}};

        while (hadamard.length < codeLength) {
            int n = hadamard.length;
            int[][] newHadamard = new int[2 * n][2 * n];

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    newHadamard[i][j] = hadamard[i][j];
                    newHadamard[i + n][j] = hadamard[i][j];
                    newHadamard[i][j + n] = hadamard[i][j];
                    newHadamard[i + n][j + n] = -hadamard[i][j];
                }
            }
            hadamard = newHadamard;
        }

        for (int i = 0; i < numberOfCodes && i < codeLength; i++) {
            System.arraycopy(hadamard[i], 0, walsh[i], 0, codeLength);
        }

        return walsh;
    }

    public void printCodes(int[][] codes) {
        System.out.println("Walsh Codes:");
        for (int[] code : codes) {
            System.out.println(Arrays.toString(code));
        }
        System.out.println();
    }
}
