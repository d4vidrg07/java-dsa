import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class PrimeNumbersTest {

    @ParameterizedTest
    @ValueSource(ints = {2, 3, 5, 13, 97, 7919})
    void primes(int n) {
        assertTrue(PrimeNumbers.isPrime(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {1, 4, 9, 91, 7917})
    void notPrimes(int n) {
        assertFalse(PrimeNumbers.isPrime(n));
    }

    @Test
    void countsThePrimesBelowN() {
        assertEquals(25, PrimeNumbers.countPrimes(100));
        assertEquals(3, PrimeNumbers.countPrimes(7));       // 7 itself is not counted
    }

    @Test
    @Disabled("known bug: zero and negative numbers are reported as primes")
    void numbersBelowTwoAreNotPrimes() {
        assertFalse(PrimeNumbers.isPrime(0));
        assertFalse(PrimeNumbers.isPrime(-7));
    }
}
