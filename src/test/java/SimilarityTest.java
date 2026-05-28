import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SimilarityTest {

    private Similarity similarity;

    @BeforeEach
    void setUp() {
        similarity = new Similarity();
    }

    @Test
    void inputNullCheck() {
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker(null, "ABCD"));
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker("ABCD", null));
    }

    @Test
    void inputEmptyCheck() {
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker("", "ABCD"));
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker("ABCD", ""));
    }

    @Test
    void inputNonUppercaseCheck() {
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker("abc", "ABCD"));
        assertThrows(IllegalArgumentException.class, () -> similarity.similarityChecker("ABCD", "123"));
    }
}