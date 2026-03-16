package main;

import java.util.*;

public class RallyRaceResult implements RaceResult {
    private String raceName;
    private Map<Driver, Integer> results = new LinkedHashMap<>();

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
    }

    public void recordResult(Driver driver, int position, int points) {
        results.put(driver, points);
        driver.addPoints(points);
    }

    public Map<Driver, Integer> getResults() {
        return results;
    }

    public String getRaceName() {
        return raceName;
    }
}