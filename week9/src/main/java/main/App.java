package main;

public class App {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();

        RallyCar gravelCar = new GravelCar("Toyota", "Yaris", 340);
        RallyCar asphaltCar = new AsphaltCar("Hyundai", "i20", 360);

        Driver d1 = new Driver("Sébastien Ogier", "France", gravelCar);
        Driver d2 = new Driver("Kalle Rovanperä", "Finland", gravelCar);
        Driver d3 = new Driver("Ott Tänak", "Estonia", asphaltCar);
        Driver d4 = new Driver("Thierry Neuville", "Belgium", asphaltCar);

        manager.registerDriver(d1);
        manager.registerDriver(d2);
        manager.registerDriver(d3);
        manager.registerDriver(d4);

        RallyRaceResult race1 = new RallyRaceResult("Rally Finland (Jyväskylä)");
        race1.recordResult(d1, 1, 25);
        race1.recordResult(d3, 2, 18);
        race1.recordResult(d2, 3, 15);
        race1.recordResult(d4, 4, 12);

        d1.setCar(asphaltCar);
        d2.setCar(asphaltCar);
        d3.setCar(gravelCar);
        d4.setCar(gravelCar);

        RallyRaceResult race2 = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        race2.recordResult(d2, 1, 25);
        race2.recordResult(d4, 2, 18);
        race2.recordResult(d1, 3, 15);
        race2.recordResult(d3, 4, 12);

        manager.addRace(race1);
        manager.addRace(race2);

        System.out.println("===== CHAMPIONSHIP STANDINGS =====");
        int position = 1;
        for (Driver d : manager.getStandings()) {
            System.out.println(
                    position + ". " + d.getName() + " (" + d.getCountry() + "): " + d.getTotalPoints() + " points");
            position++;
        }

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = manager.getLeader();
        System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + manager.getDrivers().size());
        System.out.println("Total Races: " + ChampionshipStatistics.totalRaces(manager.getRaces()));
        System.out.printf("Average Points Per Driver: %.2f%n",
                ChampionshipStatistics.averagePoints(manager.getDrivers()));
        System.out.println("Most Successful Country: " +
                ChampionshipStatistics.mostSuccessfulCountry(manager.getDrivers()));
        System.out.println("Total Championship Points: " + manager.getTotalPoints());

        System.out.println("\n===== RACE RESULTS =====");
        for (RallyRaceResult race : manager.getRaces()) {
            System.out.println("Race: " + race.getRaceName());
            int pos = 1;
            for (var entry : race.getResults().entrySet()) {
                System.out.println(" Position " + pos + ": " +
                        entry.getKey().getName() + " - " + entry.getValue() + " points");
                pos++;
            }
        }

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.println("Asphalt Car Performance: " + asphaltCar.calculatePerformance());
    }
}