package academy.tochkavhoda.misc.v2;

import academy.tochkavhoda.figures.v2.Point;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPixel {

    @Test
    public void testCreate() {
        Pixel pixel = new Pixel(10, 20, 3);
        assertAll(
                () -> assertEquals(10, pixel.getX()),
                () -> assertEquals(20, pixel.getY()),
                () -> assertEquals(3, pixel.getColor())
        );
    }

    @Test
    public void testSetColor() {
        Pixel pixel = new Pixel(10, 20, 3);
        pixel.setColor(7);
        assertEquals(7, pixel.getColor());
    }

    @Test
    public void testMove() {
        Pixel pixel = new Pixel(10, 20, 3);
        pixel.moveRel(5, -5);
        assertAll(
                () -> assertEquals(15, pixel.getX()),
                () -> assertEquals(15, pixel.getY())
        );
        pixel.moveTo(100, 200);
        assertAll(
                () -> assertEquals(100, pixel.getX()),
                () -> assertEquals(200, pixel.getY())
        );
        pixel.moveTo(new Point(1, 2));
        assertAll(
                () -> assertEquals(1, pixel.getX()),
                () -> assertEquals(2, pixel.getY())
        );
    }

    @Test
    public void testEquals() {
        Pixel pixel1 = new Pixel(10, 20, 3);
        Pixel pixel2 = new Pixel(10, 20, 3);
        Pixel pixel3 = new Pixel(10, 20, 4);
        Pixel pixel4 = new Pixel(11, 20, 3);
        assertEquals(pixel1, pixel2);
        assertNotEquals(pixel1, pixel3);
        assertNotEquals(pixel1, pixel4);
    }
}
