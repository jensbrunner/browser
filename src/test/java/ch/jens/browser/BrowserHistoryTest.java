package ch.jens.browser;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

public class BrowserHistoryTest {
    BrowserHistory browser = new BrowserHistory("ergon.ch");

    @Test
    void startsOnCorrectHomepage() {
        assertEquals("ergon.ch", browser.current());
    }

    @Test
    void visitNewPage() {
        browser.visit("airlock.com");
        assertEquals("airlock.com", browser.current());
    }

    @Test
    void backOnceReturnsHomepage() {
        browser.visit("airlock.com");
        browser.back(1);
        assertEquals("ergon.ch", browser.current());
    }

    @Test
    void onlyBackTest() {
        browser.visit("airlock.com");
        browser.visit("sbb.ch");
        browser.visit("raiffeisen.ch");
        assertEquals("raiffeisen.ch", browser.current());
        browser.back(1);
        assertEquals("sbb.ch", browser.current());
        browser.back(1);
        assertEquals("airlock.com", browser.current());
        browser.back(1);
        assertEquals("ergon.ch", browser.current());
    }

    @Test
    void invalidBackDoesNotDoAnything() {
        browser.back(1);
        assertEquals("ergon.ch", browser.current());
    }

    @Test
    void backAndForth() {
        browser.visit("sbb.ch");
        browser.back(1);
        assertEquals("ergon.ch", browser.current());
        browser.forward(1);
        assertEquals("sbb.ch", browser.current());
    }

    @Test
    void visitClearsForwardHistory() {
        BrowserHistory history = new BrowserHistory("ergon.ch");
        history.visit("airlock.com");
        history.visit("docs.airlock.com");

        history.back(1);
        history.visit("jobs.ergon.ch");

        String current = history.forward(1);

        assertEquals("jobs.ergon.ch", current);
    }

    @Test
    void rejectsBlankHomepage() {
        assertThrows(IllegalArgumentException.class,
                () -> new BrowserHistory("   "));
    }

    @Test
    void rejectsBlankVisitedUrl() {
        BrowserHistory history = new BrowserHistory("ergon.ch");

        assertThrows(IllegalArgumentException.class,
                () -> history.visit("   "));
    }

    @Test
    void rejectsNegativeBackSteps() {
        BrowserHistory history = new BrowserHistory("ergon.ch");

        assertThrows(IllegalArgumentException.class,
                () -> history.back(-1));
    }
}
