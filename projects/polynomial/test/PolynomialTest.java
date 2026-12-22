import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PolynomialTest {

    private static Polynomial pol(int... coefs) {
        return new Polynomial(coefs);
    }

    @Test
    void trailingZerosDoNotCountForTheDegree() {
        assertEquals(1, pol(1, 2, 0, 0).degree());
        assertEquals(0, pol(0, 0).degree());
        assertEquals(0, pol().degree());
        assertEquals(0, new Polynomial(null).degree());
    }

    @Test
    void changingCoefficients() {
        Polynomial p = pol(1, 2);
        p.coefficient(3, 5);
        assertArrayEquals(new int[] {1, 2, 0, 5}, p.coefficients());
        p.coefficient(3, 0);
        assertArrayEquals(new int[] {1, 2}, p.coefficients());
        p.coefficient(-1, 9);
        p.coefficient(7, 0);
        assertArrayEquals(new int[] {1, 2}, p.coefficients());
        assertEquals(0, p.coefficient(10));
    }

    @Test
    void addAndSubtract() {
        assertArrayEquals(new int[] {5, 7, 3}, pol(1, 2, 3).add(pol(4, 5)).coefficients());
        assertArrayEquals(new int[] {0}, pol(1, 2).subtract(pol(1, 2)).coefficients());
        assertArrayEquals(new int[] {-3, 0, -1}, pol(1).subtract(pol(4, 0, 1)).coefficients());
    }

    @Test
    void evaluates() {
        assertEquals(17f, pol(1, 2, 3).value(2f), 1e-6f);
    }

    @Test
    void printsFromTheHighestDegree() {
        assertEquals("5x^3+3x^2-x+1", pol(1, -1, 3, 5).toString());
        assertEquals("-x^2", pol(0, 0, -1).toString());
        assertEquals("0", new Polynomial().toString());
    }
}
