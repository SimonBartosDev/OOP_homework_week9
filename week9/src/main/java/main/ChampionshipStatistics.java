package main;

import java.util.*;

public class ChampionshipStatistics {

    public static double averagePoints(List<Driver> drivers) {
        return drivers.stream()
                .mapToInt(Driver::getTotalPoints)
                .average()
                .orElse(0);
    }

    public static String mostSuccessfulCountry(List<Driver> drivers) {
        Map<String, Integer> countryPoints = new HashMap<>();

        for (Driver d : drivers) {
            countryPoints.put(
                    d.getCountry(),
                    countryPoints.getOrDefault(d.getCountry(), 0) + d.getTotalPoints());
        }

        return countryPoints.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .get()
                .getKey();
    }

    public static int totalRaces(List<RallyRaceResult> races) {
        return races.size();
    }
}