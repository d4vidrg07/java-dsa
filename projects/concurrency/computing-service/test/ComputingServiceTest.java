import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 10, unit = TimeUnit.SECONDS)
class ComputingServiceTest {

    @Test
    void rejectsRequestsThatCanNeverBeServed() {
        ComputingService service = new ComputingService(100, 10);
        assertFalse(service.request(new Resources(101, 1)));
        assertFalse(service.request(new Resources(1, 11)));
        assertEquals(0, service.getServedResources().getCpu());
    }

    @Test
    void waitsUntilTheResourcesAreReleased() throws InterruptedException {
        ComputingService service = new ComputingService(100, 10);
        Resources most = new Resources(80, 8);
        assertTrue(service.request(most));

        Thread waiting = new Thread(() -> service.request(most));
        waiting.start();
        waiting.join(200);
        assertTrue(waiting.isAlive(), "the second client must wait");

        service.release(most);
        waiting.join();
        assertEquals(160, service.getServedResources().getCpu());
        assertEquals(16, service.getServedResources().getMem());
    }

    @Test
    void everyClientIsServed() throws InterruptedException {
        ComputingService service = new ComputingService(50, 5);
        Client[] clients = new Client[8];
        for (int i = 0; i < clients.length; i++) {
            clients[i] = new Client(i, service, new Resources(20, 2), 5);
            clients[i].start();
        }
        for (Client client : clients) {
            client.join();
        }
        assertEquals(8 * 5 * 20, service.getServedResources().getCpu());
        assertEquals(8 * 5 * 2, service.getServedResources().getMem());
    }
}
