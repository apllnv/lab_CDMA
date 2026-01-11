package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Station {
    private final String id;
    private final String word;
    private final int[] walshCode;
    private int[] encodedSignal;

    private String wordToBinary() {
        StringBuilder binary = new StringBuilder();
        for (char c : word.toCharArray()) {
            String binaryChar = String.format("%8s",
                    Integer.toBinaryString(c)).replace(' ', '0');
            binary.append(binaryChar);
        }
        return binary.toString();
    }

    public void encodeSignal() {
        String binary = wordToBinary();
        encodedSignal = new int[binary.length() * walshCode.length];

        for (int i = 0; i < binary.length(); i++) {
            int bit = (binary.charAt(i) == '1') ? 1 : -1;

            for (int j = 0; j < walshCode.length; j++) {
                encodedSignal[i * walshCode.length + j] = bit * walshCode[j];
            }
        }
    }
}
