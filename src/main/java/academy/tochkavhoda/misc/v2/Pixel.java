package academy.tochkavhoda.misc.v2;

import academy.tochkavhoda.iface.v2.Colored;
import academy.tochkavhoda.iface.v2.Movable;

import java.util.Objects;

public class Pixel implements Movable, Colored {
    private int xCoord;
    private int yCoord;
    private int fillColor;

    public Pixel(int x, int y, int color) {
        xCoord = x;
        yCoord = y;
        fillColor = color;
    }

    public int getX() {
        return xCoord;
    }

    public int getY() {
        return yCoord;
    }

    public int getColor() {
        return fillColor;
    }

    public void setColor(int color) {
        fillColor = color;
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
