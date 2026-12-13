
package agh.po.symulator;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class EngineTest {

    @Test
    public void testIncreaseSpeed() {
        Engine engine = new Engine(900, "Test");
        engine.start();

        engine.increaseSpeed();

        assertEquals(1000, engine.rpm);
    }

    @Test
    public void testDecreaseSpeed() {
        Engine engine = new Engine(900, "Test");
        engine.start();
        engine.increaseSpeed();
        engine.increaseSpeed();

        engine.decreaseSpeed();

        assertEquals(1000, engine.rpm);
    }

    @Test
    public void testMaxSpeed() {
        Engine engine = new Engine(4950, "Test");
        engine.start();

        engine.increaseSpeed();
        engine.increaseSpeed();

        assertEquals(5000, engine.rpm);
    }

    @Test
    public void testMinSpeed() {
        Engine engine = new Engine(900, "Test");
        engine.start();

        engine.decreaseSpeed();

        assertEquals(900, engine.rpm);
    }
}
