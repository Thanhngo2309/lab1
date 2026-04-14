package test.java;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import src.main.java.PrimeChecker;

public class PrimeCheckerPathTest {

    @Test
    void testLessThan2() {
        assertFalse(PrimeChecker.isPrime(0));
    }

    @Test
    void testEqual2() {
        assertTrue(PrimeChecker.isPrime(2));
    }

    @Test
    void testDivisible() {
        assertFalse(PrimeChecker.isPrime(9));
    }

    @Test
    void testPrime() {
        assertTrue(PrimeChecker.isPrime(11));
    }
}