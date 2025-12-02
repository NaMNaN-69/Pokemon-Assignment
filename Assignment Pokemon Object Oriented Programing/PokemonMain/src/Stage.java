import java.util.Random;

public class Stage {
    private final int element1;
    private final int element2;
    private final Random random;

    // Constructor to initialize the elements
    public Stage(int element1, int element2) {
        this.element1 = element1;
        this.element2 = element2;
        this.random = new Random();
    }

    //================== PUBLIC METHODS ====================//

    public int GetRandomElement() {
        return random.nextInt(2) == 0 ? element1 : element2;
    }

    public int GetRandomStar() {
        return random.nextInt(4); // Returns a random integer between 0 (inclusive) and 4 (exclusive)
    }
}
