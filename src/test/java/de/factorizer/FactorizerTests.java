package de.factorizer;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

public class FactorizerTests {
    private final Factorizer factorizer = Factorizer.getInstance();

    @Test
    @Order(100)
    void test100_factorize_regular_cases() {
        assertEquals(List.of(1), factorizer.factorize(1));
        assertEquals(List.of(2), factorizer.factorize(2));
        assertEquals(List.of(3), factorizer.factorize(3));
        assertEquals(List.of(2, 2), factorizer.factorize(4));
        assertEquals(List.of(3, 3, 3), factorizer.factorize(27));
        assertEquals(
            List.of(2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2),
            factorizer.factorize(65536)
        );
        assertEquals(List.of(7, 23, 59, 1153), factorizer.factorize(10952347));
        assertEquals(List.of(100000039), factorizer.factorize(100000039));
    }

    @Test
    @Order(200)
    void test200_factorize_corner_cases() {
        assertEquals(List.of(0), factorizer.factorize(0));

        List<Integer> maxMinusOneFactors = factorizer.factorize(Integer.MAX_VALUE - 1);
        assertTrue(!maxMinusOneFactors.isEmpty());
        assertEquals(Integer.MAX_VALUE - 1L, product(maxMinusOneFactors));

        List<Integer> maxIntFactors = factorizer.factorize(Integer.MAX_VALUE);
        assertEquals(List.of(Integer.MAX_VALUE), maxIntFactors);
    }

    @Test
    @Order(300)
    void test300_factorize_exception_cases() {
        IllegalArgumentException ex1 = assertThrows(
            IllegalArgumentException.class,
            () -> factorizer.factorize(-1)
        );
        assertEquals("illegal negative parameter: n", ex1.getMessage());

        IllegalArgumentException ex2 = assertThrows(
            IllegalArgumentException.class,
            () -> factorizer.factorize(-10)
        );
        assertEquals("illegal negative parameter: n", ex2.getMessage());

        IllegalArgumentException ex3 = assertThrows(
            IllegalArgumentException.class,
            () -> factorizer.factorize(Integer.MIN_VALUE)
        );
        assertEquals("illegal negative parameter: n", ex3.getMessage());
    }

    private long product(List<Integer> values) {
        long result = 1L;
        for (Integer value : values) {
            result *= value;
        }
        return result;
    }
}
