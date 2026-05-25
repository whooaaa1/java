package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.figures.v3.Point;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestPixel {

    @Test
    public void testCreateWithColor() throws ColorException {
        Pixel pixel = new Pixel(10, 20, Color.GREEN);
        assertAll(
                () -> assertEquals(10, pixel.getX()),
                () -> assertEquals(20, pixel.getY()),
                () -> assertEquals(Color.GREEN, pixel.getColor())
        );
    }

    @Test
    public void testCreateWithString() throws ColorException {
        Pixel pixel = new Pixel(10, 20, "BLUE");
        assertEquals(Color.BLUE, pixel.getColor());
    }

    @Test
    public void testCreateWrongColor() {
        try {
            new Pixel(0, 0, "YELLOW");
            fail();
        } catch (ColorException ex) {
            assertEquals(ColorErrorCode.WRONG_COLOR_STRING, ex.getErrorCode());
        }
        try {
            new Pixel(0, 0, (String) null);
            fail();
        } catch (ColorException ex) {
            assertEquals(ColorErrorCode.NULL_COLOR, ex.getErrorCode());
        }
        try {
            new Pixel(0, 0, (Color) null);
            fail();
        } catch (ColorException ex) {
            assertEquals(ColorErrorCode.NULL_COLOR, ex.getErrorCode());
        }
    }

    @Test
    public void testSetColor() throws ColorException {
        Pixel pixel = new Pixel(10, 20, Color.GREEN);
        pixel.setColor(Color.BLUE);
        assertEquals(Color.BLUE, pixel.getColor());
        pixel.setColor("RED");
        assertEquals(Color.RED, pixel.getColor());
        assertThrows(ColorException.class, () -> pixel.setColor((Color) null));
        assertThrows(ColorException.class, () -> pixel.setColor((String) null));
    }

    @Test
    public void testMove() throws ColorException {
        Pixel pixel = new Pixel(10, 20, Color.GREEN);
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
    public void testEquals() throws ColorException {
        Pixel pixel1 = new Pixel(10, 20, Color.GREEN);
        Pixel pixel2 = new Pixel(10, 20, Color.GREEN);
        Pixel pixel3 = new Pixel(10, 20, Color.RED);
        Pixel pixel4 = new Pixel(11, 20, Color.GREEN);
        assertEquals(pixel1, pixel2);
        assertNotEquals(pixel1, pixel3);
        assertNotEquals(pixel1, pixel4);
    }
}
