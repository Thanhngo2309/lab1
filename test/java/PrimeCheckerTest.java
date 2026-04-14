package test.java;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import src.main.java.PrimeChecker;

public class PrimeCheckerTest {

    @Test
    void testLessThan2() {
        assertFalse(PrimeChecker.isPrime(1));
    }

    @Test
    void testPrimeNumber() {
        assertTrue(PrimeChecker.isPrime(7));
    }

    @Test
    void testNonPrimeNumber() { 
        assertFalse(PrimeChecker.isPrime(4));
    }
}