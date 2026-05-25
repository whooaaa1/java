package academy.tochkavhoda.misc.v2;

import academy.tochkavhoda.iface.v2.Colored;
import academy.tochkavhoda.iface.v2.Movable;
import academy.tochkavhoda.iface.v2.Resizable;

import java.util.Objects;

public class Sprite implements Movable, Resizable, Colored {
    private int xCoord;
    private int yCoord;
    private int side;
    private int fillColor;

    public Sprite(int x, int y, int size, int color) {
        xCoord = x;
        yCoord = y;
        side = size;
        fillColor = color;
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
