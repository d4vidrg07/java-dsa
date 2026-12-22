import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class BrowserHistoryTest {

    private static BrowserHistory visited(String... urls) {
        BrowserHistory history = new BrowserHistory();
        for (String url : urls) {
            history.visit(url);
        }
        return history;
    }

    @Test
    void emptyHistory() {
        BrowserHistory history = new BrowserHistory();
        assertNull(history.getCurrentUrl());
        assertFalse(history.back());
        assertFalse(history.forward());
        assertEquals(0, history.getSize());
    }

    @Test
    void backAndForward() {
        BrowserHistory history = visited("a", "b", "c");
        assertTrue(history.back());
        assertEquals("b", history.getCurrentUrl());
        assertTrue(history.forward());
        assertEquals("c", history.getCurrentUrl());
        assertFalse(history.forward());
    }

    @Test
    void visitingAPageDropsTheForwardPages() {
        BrowserHistory history = visited("a", "b", "c");
        history.back();
        history.back();
        history.visit("d");
        assertArrayEquals(new String[] {"a", "d"}, history.getHistory());
    }

    @Test
    void revisitedNeedsTwoVisits() {
        BrowserHistory history = visited("a", "b", "a");
        assertTrue(history.revisited("a"));
        assertFalse(history.revisited("b"));
        assertFalse(history.revisited("z"));
    }
}
