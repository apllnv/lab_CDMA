package org.example;

import java.util.*;

public class Network {
    private final List<Station> stations;
    private final List<Receiver> receivers;
    private int[] multiplexedSignal;

    public Network() {
        this.stations = new ArrayList<>();
        this.receivers = new ArrayList<>();
    }

    public void addStation(Station station) {
        stations.add(station);
    }

    public void addReceiver(Receiver receiver) {
        receivers.add(receiver);
    }

    public void multiplexSignals() {
        for (Station station : stations) {
            station.encodeSignal();
        }

        int maxLength = stations.stream()
                .mapToInt(s -> s.getEncodedSignal().length)
                .max()
                .orElse(0);

        multiplexedSignal = new int[maxLength];

        for (Station station : stations) {
            int[] signal = station.getEncodedSignal();
            for (int i = 0; i < signal.length; i++) {
                multiplexedSignal[i] += signal[i];
            }
        }
    }

    public Map<String, String> decodeAllSignals() {
        Map<String, String> results = new LinkedHashMap<>();

        for (Receiver receiver : receivers) {
            String decodedWord = receiver.decodeSignal(multiplexedSignal);
            results.put(receiver.getId(), decodedWord);
        }

        return results;
    }
}
