package academy.tochkavhoda.misc.v2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPlot {

    private static final double DOUBLE_EPS = 1E-6;

    @Test
    public void testCreate() {
        Plot plot = new Plot(10, 20);
        assertAll(
                () -> assertEquals(10, plot.getWidth()),
                () -> assertEquals(20, plot.getHeight())
        );
    }

    @Test
    public void testArea() {
        Plot plot = new Plot(10, 20);
        assertEquals(200, plot.getArea(), DOUBLE_EPS);
    }

    @Test
    public void testResize() {
        Plot plot = new Plot(10, 20);
        plot.resize(3);
        assertAll(
                () -> assertEquals(30, plot.getWidth()),
                () -> assertEquals(60, plot.getHeight())
        );
    }

    @Test
    public void testStretch() {
        Plot plot = new Plot(10, 20);
        plot.stretch(2, 0.5);
        assertAll(
                () -> assertEquals(20, plot.getWidth()),
                () -> assertEquals(10, plot.getHeight())
        );
    }

    @Test
    public void testEquals() {
        Plot plot1 = new Plot(10, 20);
        Plot plot2 = new Plot(10, 20);
        Plot plot3 = new Plot(10, 21);
        assertEquals(plot1, plot2);
        assertNotEquals(plot1, plot3);
    }
}
