import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class IsPalindromeTest {

    @ParameterizedTest
    @ValueSource(ints = {0, 7, 11, 121, 1221, 1234321})
    void palindromes(int n) {
        assertTrue(IsPalindrome.isPalindrome(n));
    }

    @ParameterizedTest
    @ValueSource(ints = {-121, 10, 123, 1231, Integer.MAX_VALUE})
    void notPalindromes(int n) {
        assertFalse(IsPalindrome.isPalindrome(n));
    }

    @Test
    void countsFromZeroToN() {
        assertEquals(10, IsPalindrome.countPalindromes(9));
        assertEquals(19, IsPalindrome.countPalindromes(100));
    }
}
