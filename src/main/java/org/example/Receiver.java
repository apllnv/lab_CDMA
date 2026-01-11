package org.example;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Receiver {
    private final String id;
    private final int[] walshCode;

    public String decodeSignal(int[] multiplexedSignal) {
        StringBuilder binary = new StringBuilder();
        int codeLength = walshCode.length;
        int bitsCount = multiplexedSignal.length / codeLength;

        for (int bitIndex = 0; bitIndex < bitsCount; bitIndex++) {
            int correlation = 0;

            for (int i = 0; i < codeLength; i++) {
                correlation += multiplexedSignal[bitIndex * codeLength + i] * walshCode[i];
            }

            binary.append(correlation > 0 ? "1" : "0");
        }

        return binaryToString(binary.toString());
    }

    private String binaryToString(String binary) {
        StringBuilder text = new StringBuilder();

        for (int i = 0; i < binary.length(); i += 8) {
            String byteStr = binary.substring(i, i + 8);
            int charCode = Integer.parseInt(byteStr, 2);
            text.append((char) charCode);
        }

        return text.toString();
    }
}
