import java.util.Random;

public class Randomizer {
    public int getRandomNumber() {
        return new Random().nextInt(1000); // 0–999
    }
}
