package academy.tochkavhoda.misc.v2;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestSprite {

    @Test
    public void testCreate() {
        Sprite sprite = new Sprite(10, 20, 30, 1);
        assertAll(
                () -> assertEquals(10, sprite.getX()),
                () -> assertEquals(20, sprite.getY()),
                () -> assertEquals(30, sprite.getSize()),
                () -> assertEquals(1, sprite.getColor())
        );
    }

    @Test
    public void testMove() {
        Sprite sprite = new Sprite(10, 20, 30, 1);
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
    public void testResize() {
        Sprite sprite = new Sprite(10, 20, 30, 1);
        sprite.resize(2);
        assertEquals(60, sprite.getSize());
        sprite.resize(0.5);
        assertEquals(30, sprite.getSize());
    }

    @Test
    public void testSetColor() {
        Sprite sprite = new Sprite(10, 20, 30, 1);
        sprite.setColor(5);
        assertEquals(5, sprite.getColor());
    }

    @Test
    public void testEquals() {
        Sprite sprite1 = new Sprite(10, 20, 30, 1);
        Sprite sprite2 = new Sprite(10, 20, 30, 1);
        Sprite sprite3 = new Sprite(10, 20, 30, 2);
        Sprite sprite4 = new Sprite(10, 20, 40, 1);
        assertEquals(sprite1, sprite2);
        assertNotEquals(sprite1, sprite3);
        assertNotEquals(sprite1, sprite4);
    }
}
