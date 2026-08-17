package com.example.f1_yonetim.config;

import com.example.f1_yonetim.model.CarPart;
import com.example.f1_yonetim.model.Driver;
import com.example.f1_yonetim.model.PartType;
import com.example.f1_yonetim.model.Team;
import com.example.f1_yonetim.repository.CarPartRepository;
import com.example.f1_yonetim.repository.DriverRepository;
import com.example.f1_yonetim.repository.TeamRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class DataInitializer implements CommandLineRunner {

    private final TeamRepository teamRepository;
    private final DriverRepository driverRepository;
    private final CarPartRepository carPartRepository;

    public DataInitializer(TeamRepository teamRepository, DriverRepository driverRepository, CarPartRepository carPartRepository) {
        this.teamRepository = teamRepository;
        this.driverRepository = driverRepository;
        this.carPartRepository = carPartRepository;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Veritabaninda zaten kayitli takim varsa tekrar yukleme yapma
        if (teamRepository.count() > 0) {
            return;
        }

        // Tum takimlar icin baslangic butcesi: $215.000.000
        final double INITIAL_BUDGET = 215000000.0;

        // 1. Mercedes
        Team mercedes = createTeam("Mercedes", "Toto Wolff", "Brackley, United Kingdom", INITIAL_BUDGET);
        createDriver("RUS", "George Russell", 88, 18000000.0, 18000000.0, 2, mercedes);
        createDriver("ANT", "Kimi Antonelli", 81, 3000000.0, 3000000.0, 3, mercedes);

        // 2. Ferrari
        Team ferrari = createTeam("Ferrari", "Fred Vasseur", "Maranello, Italy", INITIAL_BUDGET);
        createDriver("LEC", "Charles Leclerc", 90, 35000000.0, 35000000.0, 3, ferrari);
        createDriver("HAM", "Lewis Hamilton", 92, 45000000.0, 45000000.0, 2, ferrari);

        // 3. McLaren
        Team mclaren = createTeam("McLaren", "Andrea Stella", "Woking, United Kingdom", INITIAL_BUDGET);
        createDriver("NOR", "Lando Norris", 91, 25000000.0, 25000000.0, 3, mclaren);
        createDriver("PIA", "Oscar Piastri", 88, 12000000.0, 12000000.0, 2, mclaren);

        // 4. Red Bull Racing
        Team redBull = createTeam("Red Bull Racing", "Christian Horner", "Milton Keynes, United Kingdom", INITIAL_BUDGET);
        createDriver("VER", "Max Verstappen", 96, 55000000.0, 55000000.0, 4, redBull);
        createDriver("HAD", "Isack Hadjar", 78, 2000000.0, 2000000.0, 2, redBull);

        // 5. Aston Martin
        Team astonMartin = createTeam("Aston Martin", "Mike Krack", "Silverstone, United Kingdom", INITIAL_BUDGET);
        createDriver("ALO", "Fernando Alonso", 89, 20000000.0, 20000000.0, 2, astonMartin);
        createDriver("STR", "Lance Stroll", 77, 8000000.0, 8000000.0, 2, astonMartin);

        // 6. Alpine
        Team alpine = createTeam("Alpine", "Oliver Oakes", "Enstone, United Kingdom", INITIAL_BUDGET);
        createDriver("GAS", "Pierre Gasly", 83, 10000000.0, 10000000.0, 2, alpine);
        createDriver("COL", "Franco Colapinto", 78, 2500000.0, 2500000.0, 2, alpine);

        // 7. Williams
        Team williams = createTeam("Williams", "James Vowles", "Grove, United Kingdom", INITIAL_BUDGET);
        createDriver("SAI", "Carlos Sainz", 88, 14000000.0, 14000000.0, 2, williams);
        createDriver("ALB", "Alexander Albon", 84, 8000000.0, 8000000.0, 2, williams);

        // 8. Racing Bulls
        Team racingBulls = createTeam("Racing Bulls", "Laurent Mekies", "Faenza, Italy", INITIAL_BUDGET);
        createDriver("LAW", "Liam Lawson", 80, 3000000.0, 3000000.0, 2, racingBulls);
        createDriver("LIN", "Arvid Lindblad", 75, 1500000.0, 1500000.0, 3, racingBulls);

        // 9. Haas F1 Team
        Team haas = createTeam("Haas F1 Team", "Ayao Komatsu", "Kannapolis, United States", INITIAL_BUDGET);
        createDriver("OCO", "Esteban Ocon", 82, 7000000.0, 7000000.0, 2, haas);
        createDriver("BEA", "Oliver Bearman", 78, 2000000.0, 2000000.0, 3, haas);

        // 10. Audi
        Team audi = createTeam("Audi", "Mattia Binotto", "Hinwil, Switzerland", INITIAL_BUDGET);
        createDriver("HUL", "Nico Hulkenberg", 82, 5000000.0, 5000000.0, 2, audi);
        createDriver("BOR", "Gabriel Bortoleto", 77, 2000000.0, 2000000.0, 2, audi);

        // 11. Cadillac F1 Team
        Team cadillac = createTeam("Cadillac F1 Team", "Graeme Lowdon", "Detroit, United States", INITIAL_BUDGET);
        createDriver("BOT", "Valtteri Bottas", 82, 8000000.0, 8000000.0, 2, cadillac);
        createDriver("PER", "Sergio Perez", 81, 9000000.0, 9000000.0, 2, cadillac);

        // Transfer Pazari icin Serbest Oyuncular (Free Agent Havuzu)
        createDriver("TSU", "Yuki Tsunoda", 82, 0.0, 5000000.0, 0, null);
        createDriver("RIC", "Daniel Ricciardo", 81, 0.0, 6000000.0, 0, null);
        createDriver("MAG", "Kevin Magnussen", 80, 0.0, 4000000.0, 0, null);
        createDriver("ZHO", "Guanyu Zhou", 77, 0.0, 3000000.0, 0, null);
        createDriver("SCH", "Mick Schumacher", 78, 0.0, 2500000.0, 0, null);
        createDriver("DRU", "Felipe Drugovich", 77, 0.0, 1800000.0, 0, null);
        createDriver("POU", "Theo Pourchaire", 76, 0.0, 1500000.0, 0, null);
        createDriver("SAR", "Logan Sargeant", 74, 0.0, 1000000.0, 0, null);
        createDriver("VET", "Sebastian Vettel", 89, 0.0, 18000000.0, 0, null);
        createDriver("VES", "Frederik Vesti", 75, 0.0, 1200000.0, 0, null);
        createDriver("MSC", "Michael Schumacher", 98, 0.0, 60000000.0, 0, null);
        createDriver("SEN", "Ayrton Senna", 98, 0.0, 60000000.0, 0, null);
        createDriver("FAN", "Juan Manuel Fangio", 97, 0.0, 55000000.0, 0, null);
        createDriver("CLA", "Jim Clark", 96, 0.0, 50000000.0, 0, null);
        createDriver("PRO", "Alain Prost", 95, 0.0, 45000000.0, 0, null);
        createDriver("LAU", "Niki Lauda", 94, 0.0, 40000000.0, 0, null);
        createDriver("GVI", "Gilles Villeneuve", 93, 0.0, 35000000.0, 0, null);
        createDriver("HAK", "Mika Hakkinen", 92, 0.0, 30000000.0, 0, null);
        createDriver("RAI", "Kimi Raikkonen", 91, 0.0, 25000000.0, 0, null);
        createDriver("MAN", "Nigel Mansell", 90, 0.0, 22000000.0, 0, null);
        createDriver("BOL", "Cem Bolukbasi", 73, 0.0, 900000.0, 0, null);
        createDriver("HUN", "James Hunt", 91, 0.0, 28000000.0, 0, null);
        createDriver("BUT", "Jenson Button", 87, 0.0, 15000000.0, 0, null);
        createDriver("MAS", "Felipe Massa", 86, 0.0, 12000000.0, 0, null);
        createDriver("BAR", "Rubens Barrichello", 85, 0.0, 10000000.0, 0, null);
        createDriver("MON", "Juan Pablo Montoya", 88, 0.0, 16000000.0, 0, null);
        createDriver("WEB", "Mark Webber", 86, 0.0, 12000000.0, 0, null);
        createDriver("COU", "David Coulthard", 85, 0.0, 10000000.0, 0, null);
        createDriver("HIL", "Damon Hill", 87, 0.0, 14000000.0, 0, null);
        createDriver("VIL", "Jacques Villeneuve", 87, 0.0, 15000000.0, 0, null);
        createDriver("ROS", "Nico Rosberg", 88, 0.0, 16000000.0, 0, null);
    }

    private Team createTeam(String name, String principal, String hq, Double budget) {
        Team team = new Team();
        team.setName(name);
        team.setTeamPrincipal(principal);
        team.setHqLocation(hq);
        team.setBudget(budget);
        team = teamRepository.save(team);

        createDefaultPartsForTeam(team);

        return team;
    }

    private void createDefaultPartsForTeam(Team team) {
        for (PartType type : PartType.values()) {
            CarPart part = new CarPart();
            part.setPartType(type);
            part.setLevel(1);
            part.setPerformancePoints(50.0);
            part.setTeam(team);
            carPartRepository.save(part);
        }
    }

    private void createDriver(String id, String name, int rating, Double salary, Double expectedSalary, Integer contractYears, Team team) {
        Driver driver = new Driver();
        driver.setId(id.toUpperCase());
        driver.setName(name);
        driver.setRaceRating(rating);
        driver.setSalary(salary);
        driver.setExpectedSalary(expectedSalary);
        driver.setContractYears(contractYears);
        driver.setTeam(team);
        driverRepository.save(driver);
    }
}