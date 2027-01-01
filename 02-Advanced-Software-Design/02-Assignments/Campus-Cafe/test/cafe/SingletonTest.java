package cafe;

import static org.junit.jupiter.api.Assertions.*;

import cafe.singleton.OrderNumberSequence;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.*;
import org.junit.jupiter.api.Test;

class SingletonTest {
    @Test void getInstanceAlwaysReturnsTheSameObject() {
        assertSame(OrderNumberSequence.getInstance(), OrderNumberSequence.getInstance());
    }

    @Test void theOnlyConstructorIsPrivate() {
        assertEquals(1, OrderNumberSequence.class.getDeclaredConstructors().length);
        assertTrue(Modifier.isPrivate(OrderNumberSequence.class.getDeclaredConstructors()[0].getModifiers()));
    }

    @Test void fiftyThreadsNeverGetTheSameNumber() throws Exception {
        int threads = 50;
        int perThread = 1000;
        Set<Integer> numbers = ConcurrentHashMap.newKeySet();
        CountDownLatch start = new CountDownLatch(1);
        ExecutorService pool = Executors.newFixedThreadPool(threads);
        List<Future<?>> jobs = new ArrayList<>();
        for (int i = 0; i < threads; i++) {
            jobs.add(pool.submit(() -> {
                start.await();
                for (int j = 0; j < perThread; j++) {
                    numbers.add(OrderNumberSequence.getInstance().nextNumber());
                }
                return null;
            }));
        }
        start.countDown();
        for (Future<?> job : jobs) {
            job.get(20, TimeUnit.SECONDS);
        }
        pool.shutdown();
        assertEquals(threads * perThread, numbers.size());
    }
}
