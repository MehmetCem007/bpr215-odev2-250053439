import java.util.Random;

public class RunnerGenerator {
    private static final String[] FIRST_NAMES = {
            "Ayşe", "Mehmet", "Elif", "Can", "Zeynep",
            "Emre", "Selin", "Burak", "Deniz", "Ece"
    };
    private static final String[] LAST_NAMES = {
            "Yılmaz", "Kaya", "Demir", "Çelik",
            "Şahin", "Aydın", "Öztürk", "Arslan"
    };
    private static final String[] CITIES = {
            "Alanya", "Antalya", "Manavgat", "Konya", "İzmir", "Ankara"
    };

    public static Runner[] generate(int count, long seed) {
        Random random = new Random(seed);
        Runner[] runners = new Runner[count];
        for (int i = 0; i < count; i++) {
            String name = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)] + " "
                    + LAST_NAMES[random.nextInt(LAST_NAMES.length)];
            String city = CITIES[random.nextInt(CITIES.length)];
            int finishSeconds = 9000 + random.nextInt(12601); // 2,5 ile 6 saat arası
            runners[i] = new Runner(1001 + i, name, city, finishSeconds);
        }
        return runners;
    }
}