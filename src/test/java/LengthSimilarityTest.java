import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LengthSimilarityTest {

    LengthSimilarity lengthSimilarity;

    @BeforeEach
    void setUp() {
        lengthSimilarity = new LengthSimilarity();
    }

    @Test
    void sameLength_returns60() {
        assertEquals(60.0, lengthSimilarity.calculate("ASD", "DSA"));
    }

    @Test
    void doubleLength_returns0() {
        assertEquals(0.0, lengthSimilarity.calculate("A", "BB"));
    }

    @Test
    void length5vs3_returns20() {
        assertEquals(20.0, lengthSimilarity.calculate("AAABB", "BAA"));
    }

    @Test
    void length2vs3_returns30() {
        assertEquals(30.0, lengthSimilarity.calculate("AA", "AAE"));
    }
}
