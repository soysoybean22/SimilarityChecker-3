public class Similarity {

    double similarityChecker(String source, String target) {
        inputStringChecker(source, target);

        LengthSimilarity lengthSimilarity = new LengthSimilarity();

        double totalScore = 0;

        totalScore += lengthSimilarity.calculate(source, target);

        return totalScore;
    }

    private void inputStringChecker(String source, String target) {
        validateString(source);
        validateString(target);
    }

    private void validateString(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException();
        }
        for (char c : value.toCharArray()) {
            if (!Character.isUpperCase(c)) {
                throw new IllegalArgumentException();
            }
        }
    }
}
