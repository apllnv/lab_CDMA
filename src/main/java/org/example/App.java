package org.example;

import java.util.Map;

/**
 * Hello world!
 */
public class App {
    private static final int CODE_LENGTH = 8;
    private static final String[] STATION_IDS = {"A", "B", "C", "D"};
    private static final String[] STATION_WORDS = {"GOD", "CAT", "HAM", "SUN"};

    public static void main(String[] args) {
        WalshCodeGenerator codeGenerator = new WalshCodeGenerator(CODE_LENGTH);
        int[][] walshCodes = codeGenerator.generateCodes(STATION_IDS.length);
        codeGenerator.printCodes(walshCodes);

        Network network = new Network();

        for (int i = 0; i < STATION_IDS.length; i++) {
            Station station = new Station(
                    STATION_IDS[i],
                    STATION_WORDS[i],
                    walshCodes[i],
                    null
            );
            network.addStation(station);
        }

        for (int i = 0; i < STATION_IDS.length; i++) {
            Receiver receiver = new Receiver(
                    "Receiver_" + STATION_IDS[i],
                    walshCodes[i]
            );
            network.addReceiver(receiver);
        }

        network.multiplexSignals();
        Map<String, String> decodedResults = network.decodeAllSignals();
        for (Map.Entry<String, String> entry : decodedResults.entrySet()) {
            System.out.println(entry.getKey() + " received: " + entry.getValue());
        }

        System.out.println("\nVerification");

        for (int i = 0; i < STATION_IDS.length; i++) {
            String expected = STATION_WORDS[i];
            String actual = decodedResults.get("Receiver_" + STATION_IDS[i]);

            System.out.printf(
                    "Station %s: Expected '%s', Received '%s'\n",
                    STATION_IDS[i], expected, actual
            );
        }
    }
}