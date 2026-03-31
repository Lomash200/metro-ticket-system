package com.metro.ticketsystem.config;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

@Component
public class StationConfig {

    private final Map<String, Integer> stationMap = new HashMap<>();

    @PostConstruct
    public void loadStations() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = new ClassPathResource("stations.json").getInputStream();

        JsonNode root = mapper.readTree(is).get("stations");

        root.fields().forEachRemaining(entry -> {
            // Store stations in uppercase (for case-insensitive support)
            stationMap.put(entry.getKey().toUpperCase(), entry.getValue().get("price").asInt());
        });
    }

    // Get price difference between two stations
    public int getPrice(String source, String dest) {
        source = source.toUpperCase();
        dest = dest.toUpperCase();

        validateStation(source);
        validateStation(dest);

        return Math.abs(stationMap.get(dest) - stationMap.get(source));
    }

    // Check if station exists
    public boolean contains(String station) {
        return stationMap.containsKey(station.toUpperCase());
    }

    // Get single station price (optional utility)
    public int getStationPrice(String station) {
        station = station.toUpperCase();
        validateStation(station);
        return stationMap.get(station);
    }

    // Validate station existence
    private void validateStation(String station) {
        if (!stationMap.containsKey(station)) {
            throw new RuntimeException("Invalid station: " + station);
        }
    }
}