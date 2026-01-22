public enum TaskPriority {
    LOW(1),
    MEDIUM(2),
    HIGH(3),
    CRITICAL(4);

    private final int score;

    TaskPriority(int score) {
        this.score = score;
    }

    public int getScore() {
        return score;
    }
}