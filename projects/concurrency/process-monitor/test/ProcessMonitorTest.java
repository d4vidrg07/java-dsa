import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 20, unit = TimeUnit.SECONDS)
class ProcessMonitorTest {

    @Test
    void limitsMustBePositive() {
        assertThrows(IllegalArgumentException.class, () -> new ProcessMonitor(0, 1));
        assertThrows(IllegalArgumentException.class, () -> new ProcessMonitor(1, 0));
    }

    @Test
    void neverExceedsTheLimits() throws InterruptedException {
        ProcessMonitor monitor = new ProcessMonitor(2, 1);
        AtomicInteger scales = new AtomicInteger();
        AtomicInteger resizes = new AtomicInteger();
        AtomicInteger violations = new AtomicInteger();
        Thread[] threads = new Thread[9];
        for (int i = 0; i < threads.length; i++) {
            // one third needs both processes, one third only scales, one third only resizes
            Image image = new Image(i % 3 != 2, i % 3 != 1);
            threads[i] = new Thread(() -> {
                try {
                    for (int n = 0; n < 20; n++) {
                        monitor.request(image);
                        if (image.scale() && scales.incrementAndGet() > 2) violations.incrementAndGet();
                        if (image.resize() && resizes.incrementAndGet() > 1) violations.incrementAndGet();
                        Thread.sleep(1);
                        if (image.scale()) scales.decrementAndGet();
                        if (image.resize()) resizes.decrementAndGet();
                        monitor.release(image);
                    }
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            });
            threads[i].start();
        }
        for (Thread thread : threads) {
            thread.join();
        }
        assertEquals(0, violations.get());
        assertEquals(6 * 20, monitor.getScales());
        assertEquals(6 * 20, monitor.getResizes());
    }
}
