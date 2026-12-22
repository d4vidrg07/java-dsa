import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;
import org.junit.jupiter.api.Test;

class LoanRegisterTest {

    private static final Loan[] LOANS = {
        new Loan("a", 0), new Loan("b", 2), new Loan("c", 0), new Loan("d", 1)
    };

    private static String names(Loan[] loans) {
        return String.join(",", Arrays.stream(loans).map(loan -> loan.name).toList());
    }

    @Test
    void attendsReturnsInOrderAndCollectsPenalties() {
        LoanRegister register = new LoanRegister(LOANS);
        assertEquals("a", register.attendReturn().name);
        assertEquals("b", register.attendReturn().name);
        assertEquals(4, register.getPenaltiesCollected());
        assertEquals("c,d", names(register.getLoans()));
    }

    @Test
    void emptyRegister() {
        LoanRegister register = new LoanRegister();
        assertNull(register.attendReturn());
        assertEquals(0, register.getLoans().length);
    }

    @Test
    void getOverdueDoesNotChangeTheRegister() {
        LoanRegister register = new LoanRegister(LOANS);
        assertEquals("b,d", names(register.getOverdue()));
        assertEquals("a,b,c,d", names(register.getLoans()));
    }

    @Test
    void separateOverdueMovesTheLoans() {
        LoanRegister register = new LoanRegister(LOANS);
        LoanRegister overdue = register.separateOverdue();
        assertEquals("b,d", names(overdue.getLoans()));
        assertEquals("a,c", names(register.getLoans()));
        register.appendLoan(new Loan("e", 0));
        assertEquals("a,c,e", names(register.getLoans()));
    }
}
