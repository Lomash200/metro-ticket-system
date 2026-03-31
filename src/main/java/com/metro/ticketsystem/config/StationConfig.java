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

    private Map<String, Integer> stationMap = new HashMap<>();

    @PostConstruct
    public void loadStations() throws Exception {
        ObjectMapper mapper = new ObjectMapper();
        InputStream is = new ClassPathResource("stations.json").getInputStream();

        JsonNode root = mapper.readTree(is).get("stations");

        root.fields().forEachRemaining(entry -> {
            stationMap.put(entry.getKey(), entry.getValue().get("price").asInt());
        });
    }

    public int getPrice(String source, String dest) {
        return Math.abs(stationMap.get(dest) - stationMap.get(source));
    }
}