public class LengthSimilarity {

    private static final int MAX_SCORE = 60;
    private static final int LENGTH_PENALTY_THRESHOLD = 2;

    public double calculate(String source, String target) {
        int shorterLength = Math.min(source.length(), target.length());
        int longerLength = Math.max(source.length(), target.length());

        if (longerLength >= shorterLength * LENGTH_PENALTY_THRESHOLD) {
            return 0.0;
        }

        double score = (1 - (longerLength - shorterLength) / (double) shorterLength) * MAX_SCORE;
        return Math.round(score * 10.0) / 10.0;
    }
}
