import static org.junit.jupiter.api.Assertions.*;

import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Timeout;

@Timeout(value = 10, unit = TimeUnit.SECONDS)
class GolfClubTest {

    /** Starts a thread that reserves the equipment and never returns it. */
    private static Thread reserve(GolfClub club, int balls, int sticks) {
        Thread player = new Thread(() -> {
            try {
                club.reserve(1, 'e', balls, sticks);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        });
        player.setDaemon(true);
        player.start();
        return player;
    }

    @Test
    void waitsUntilThereAreEnoughBallsAndSticks() throws InterruptedException {
        GolfClub club = new GolfClub(5, 5);
        club.reserve(0, 'n', 5, 2);

        Thread player = reserve(club, 1, 3);
        player.join(200);
        assertTrue(player.isAlive(), "there are sticks but no balls");

        club.giveBack(0, 'n', 5, 2);
        player.join();
    }

    @Test
    void aReturnWakesUpEveryWaitingPlayer() throws InterruptedException {
        GolfClub club = new GolfClub(4, 4);
        club.reserve(0, 'n', 4, 4);
        Thread first = reserve(club, 2, 2);
        Thread second = reserve(club, 2, 2);
        first.join(100);
        club.giveBack(0, 'n', 4, 4);
        first.join();
        second.join();
    }

    @Test
    void anInterruptedPlayerStopsWaiting() throws InterruptedException {
        GolfClub club = new GolfClub(1, 1);
        Thread player = reserve(club, 2, 2);
        player.interrupt();
        player.join();
    }
}
