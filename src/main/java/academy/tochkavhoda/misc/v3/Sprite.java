package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.iface.v3.Colored;
import academy.tochkavhoda.iface.v3.Movable;
import academy.tochkavhoda.iface.v3.Resizable;

import java.util.Objects;

public class Sprite implements Movable, Resizable, Colored {
    private int xCoord;
    private int yCoord;
    private int side;
    private Color fillColor;

    public Sprite(int x, int y, int size, Color color) throws ColorException {
        xCoord = x;
        yCoord = y;
        side = size;
        setColor(color);
    }

    public Sprite(int x, int y, int size, String colorString) throws ColorException {
        this(x, y, size, Color.colorFromString(colorString));
    }

    public int getX() {
        return xCoord;
    }

    public int getY() {
        return yCoord;
    }

    public int getSize() {
        return side;
    }

    public Color getColor() {
        return fillColor;
    }

    public void setColor(Color color) throws ColorException {
        if (color == null) {
            throw new ColorException(ColorErrorCode.NULL_COLOR);
        }
        fillColor = color;
    }

    public void setColor(String colorString) throws ColorException {
        setColor(Color.colorFromString(colorString));
    }

    public void moveTo(int x, int y) {
        xCoord = x;
        yCoord = y;
    }

    public void moveRel(int dx, int dy) {
        xCoord = xCoord + dx;
        yCoord = yCoord + dy;
    }

    public void resize(double ratio) {
        side = (int) (side * ratio);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Sprite other = (Sprite) obj;
        return xCoord == other.xCoord && yCoord == other.yCoord && side == other.side && fillColor == other.fillColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(xCoord, yCoord, side, fillColor);
    }
}
