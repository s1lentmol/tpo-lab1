package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.junit.jupiter.api.Assertions.*;

public class ArccosTest {

    private static final double EPSILON = 1e-4; // 

    @ParameterizedTest(name = "arccos({0}) should be approximately {1}")
    @CsvSource({
        // x, expected arccos(x)
        "0.0,  1.57079632679", // PI/2
        "0.5,  1.0471975512",  // PI/3
        "-0.5, 2.09439510239", // 2PI/3
        "1.0,  0.0",           // 0
        "-1.0, 3.14159265359", // PI
        "0.70710678118, 0.78539816339", // sqrt(2)/2 -> PI/4
        "-0.70710678118, 2.35619449019", // -sqrt(2)/2 -> 3PI/4
        "0.86602540378, 0.52359877559", // sqrt(3)/2 -> PI/6
        "-0.86602540378, 2.61799387799" // -sqrt(3)/2 -> 5PI/6
    })
    void testArccosTableValues(double x, double expected) {
        double result = Arccos.arccos(x);
        assertEquals(expected, result, EPSILON);
    }
    
    @ParameterizedTest(name = "Exception for out of range argument: {0}")
    @CsvSource({
        "1.1",
        "-1.1", 
        "2.0",
        "-5.0"
    })
    void testArccosOutOfRange(double x) {
        assertThrows(IllegalArgumentException.class, () -> {
            Arccos.arccos(x);
        });
    }

    @ParameterizedTest(name = "Check symmetry: arccos({0}) + arccos(-{0}) == PI")
    @CsvSource({
        "0.1",
        "0.25",
        "0.333",
        "0.9"
    })
    void testArccosSymmetry(double x) {
        // arccos(x) + arccos(-x) = PI
        double valPositive = Arccos.arccos(x);
        double valNegative = Arccos.arccos(-x);
        assertEquals(Math.PI, valPositive + valNegative, 1e-5);
    }
}
