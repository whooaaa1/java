package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.colors.v3.ColorException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestSprite {

    @Test
    public void testCreateWithColor() throws ColorException {
        Sprite sprite = new Sprite(10, 20, 30, Color.GREEN);
        assertAll(
                () -> assertEquals(10, sprite.getX()),
                () -> assertEquals(20, sprite.getY()),
                () -> assertEquals(30, sprite.getSize()),
                () -> assertEquals(Color.GREEN, sprite.getColor())
        );
    }

    @Test
    public void testCreateWithString() throws ColorException {
        Sprite sprite = new Sprite(10, 20, 30, "BLUE");
        assertEquals(Color.BLUE, sprite.getColor());
    }

    @Test
    public void testCreateWrongColor() {
        try {
            new Sprite(0, 0, 1, "PURPLE");
            fail();
        } catch (ColorException ex) {
            assertEquals(ColorErrorCode.WRONG_COLOR_STRING, ex.getErrorCode());
        }
        try {
            new Sprite(0, 0, 1, (Color) null);
            fail();
        } catch (ColorException ex) {
            assertEquals(ColorErrorCode.NULL_COLOR, ex.getErrorCode());
        }
    }

    @Test
    public void testMove() throws ColorException {
        Sprite sprite = new Sprite(10, 20, 30, Color.GREEN);
        sprite.moveRel(100, 50);
        assertAll(
                () -> assertEquals(110, sprite.getX()),
                () -> assertEquals(70, sprite.getY())
        );
        sprite.moveTo(0, 0);
        assertAll(
                () -> assertEquals(0, sprite.getX()),
                () -> assertEquals(0, sprite.getY())
        );
    }

    @Test
    public void testResize() throws ColorException {
        Sprite sprite = new Sprite(10, 20, 30, Color.GREEN);
        sprite.resize(2);
        assertEquals(60, sprite.getSize());
        sprite.resize(0.5);
        assertEquals(30, sprite.getSize());
    }

    @Test
    public void testSetColor() throws ColorException {
        Sprite sprite = new Sprite(10, 20, 30, Color.GREEN);
        sprite.setColor(Color.BLUE);
        assertEquals(Color.BLUE, sprite.getColor());
        sprite.setColor("RED");
        assertEquals(Color.RED, sprite.getColor());
        assertThrows(ColorException.class, () -> sprite.setColor((String) null));
    }

    @Test
    public void testEquals() throws ColorException {
        Sprite sprite1 = new Sprite(10, 20, 30, Color.GREEN);
        Sprite sprite2 = new Sprite(10, 20, 30, Color.GREEN);
        Sprite sprite3 = new Sprite(10, 20, 30, Color.RED);
        Sprite sprite4 = new Sprite(10, 20, 40, Color.GREEN);
        assertEquals(sprite1, sprite2);
        assertNotEquals(sprite1, sprite3);
        assertNotEquals(sprite1, sprite4);
    }
}
