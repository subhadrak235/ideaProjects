public class Main {
    public static void main(String[] args) {
        int score;
        int levelCompleted;
        int bonus;
        int finalScore;
        boolean gameOver = true;
        calculateScore();
        score = 10000;
        levelCompleted = 8;
        bonus = 200;
        finalScore = score;
        if (gameOver) {
            finalScore += (levelCompleted * bonus);
            System.out.println("It is "+ finalScore);
        }
    }

    public static void calculateScore() {
        boolean gameOver = true;
        int score = 800;
        int levelCompleted = 5;
        int bonus = 100;
        if (gameOver) {
            score += (levelCompleted * bonus);
            System.out.println("It is Method "+score);
        }
    }
}
