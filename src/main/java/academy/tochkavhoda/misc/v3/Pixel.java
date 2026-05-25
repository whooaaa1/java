package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.iface.v3.Colored;
import academy.tochkavhoda.iface.v3.Movable;

import java.util.Objects;

public class Pixel implements Movable, Colored {
    private int xCoord;
    private int yCoord;
    private Color fillColor;

    public Pixel(int x, int y, Color color) throws ColorException {
        xCoord = x;
        yCoord = y;
        setColor(color);
    }

    public Pixel(int x, int y, String colorString) throws ColorException {
        this(x, y, Color.colorFromString(colorString));
    }

    public int getX() {
        return xCoord;
    }

    public int getY() {
        return yCoord;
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

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Pixel other = (Pixel) obj;
        return xCoord == other.xCoord && yCoord == other.yCoord && fillColor == other.fillColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(xCoord, yCoord, fillColor);
    }
}
