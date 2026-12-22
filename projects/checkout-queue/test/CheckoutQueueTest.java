import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CheckoutQueueTest {

    private static CheckoutQueue queueOf(double... costs) {
        CheckoutQueue queue = new CheckoutQueue();
        for (double cost : costs) {
            queue.enqueue(new Client("client " + cost, cost));
        }
        return queue;
    }

    @Test
    void servesInArrivalOrderAndAddsUpSales() {
        CheckoutQueue queue = queueOf(10, 5.5);
        assertEquals(10, queue.dequeue().totalCost);
        assertEquals(5.5, queue.dequeue().totalCost);
        assertNull(queue.dequeue());
        assertEquals(15.5, queue.getDailySales());
        assertEquals(0, queue.size());
    }

    @Test
    void canBeUsedAgainAfterBeingEmptied() {
        CheckoutQueue queue = queueOf(1);
        queue.dequeue();
        queue.enqueue(new Client("new", 2));
        assertEquals(1, queue.size());
        assertEquals(2, queue.dequeue().totalCost);
    }

    @Test
    void splitKeepsEvenPositionsAndReturnsOddOnes() {
        CheckoutQueue even = queueOf(0, 1, 2, 3, 4);
        CheckoutQueue odd = even.split();
        assertEquals(3, even.size());
        assertEquals(2, odd.size());
        assertEquals(0, even.dequeue().totalCost);
        assertEquals(2, even.dequeue().totalCost);
        assertEquals(1, odd.dequeue().totalCost);
        assertEquals(3, odd.dequeue().totalCost);
    }
}
