import java.util.Random;

public class infoGen {
    private static final Random random = new Random();

   

    public int generateHealthScore() {
           int roll = random.nextInt(100);

            if (roll < 50) {
                return random.nextInt(21) + 80; // 80-100
            }
            else if (roll < 80) {
                return random.nextInt(20) + 60; // 60-79
            }
            else if (roll < 95) {
                return random.nextInt(20) + 40; // 40-59
            }
            else {
                return random.nextInt(40); // 0-39
            }
    }

    public int generateVoltageRating() {
        return random.nextInt(251) + 50; // 50 to 300
    }
}