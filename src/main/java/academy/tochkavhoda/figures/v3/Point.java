package academy.tochkavhoda.figures.v3;

import academy.tochkavhoda.iface.v3.Movable;

public class Point implements Movable {

    private int xCoord;
    private int yCoord;

    public Point(int x, int y) {
        xCoord = x;
        yCoord = y;
    }

    public Point() {
        xCoord = 0;
        yCoord = 0;
    }

    public int getX() {
        return xCoord;
    }

    public void setX(int x) {
        xCoord = x;
    }

    public int getY() {
        return yCoord;
    }

    public void setY(int y) {
        yCoord = y;
    }

    public void moveTo(int newX, int newY) {
        setX(newX);
        setY(newY);
    }

    public void moveRel(int dx, int dy) {
        xCoord = xCoord + dx;
        yCoord = yCoord + dy;
    }

    @Override
    public int hashCode() {
        int multiplier = 31;
        int hash = 1;
        hash = multiplier * hash + xCoord;
        hash = multiplier * hash + yCoord;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof Point)) {
            return false;
        }
        Point another = (Point) obj;
        return xCoord == another.xCoord && yCoord == another.yCoord;
    }
}
