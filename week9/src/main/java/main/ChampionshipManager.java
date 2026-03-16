package main;

import java.util.*;

public class ChampionshipManager {
    private static ChampionshipManager instance;

    private List<Driver> drivers = new ArrayList<>();
    private List<RallyRaceResult> races = new ArrayList<>();

    private ChampionshipManager() {
    }

    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    public void registerDriver(Driver driver) {
        drivers.add(driver);
    }

    public void addRace(RallyRaceResult race) {
        races.add(race);
    }

    public List<Driver> getStandings() {
        drivers.sort((d1, d2) -> d2.getTotalPoints() - d1.getTotalPoints());
        return drivers;
    }

    public Driver getLeader() {
        return getStandings().get(0);
    }

    public int getTotalPoints() {
        return drivers.stream().mapToInt(Driver::getTotalPoints).sum();
    }

    public List<RallyRaceResult> getRaces() {
        return races;
    }

    public List<Driver> getDrivers() {
        return drivers;
    }
}