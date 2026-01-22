package academy.tochkavhoda.figures.v1;

import java.util.Objects;

public class Circle {
    private int centerX;
    private int centerY;
    private int rad;

    public Circle(Point center, int radius) {
        centerX = center.getX();
        centerY = center.getY();
        rad = radius;
    }

    public Circle(int xCenter, int yCenter, int radius) {
        centerX = xCenter;
        centerY = yCenter;
        rad = radius;
    }

    public Circle(int radius) {
        centerX = 0;
        centerY = 0;
        rad = radius;
    }

    public Circle() {
        this(0, 0, 1);
    }

    public Point getCenter() {
        return new Point(centerX, centerY);
    }

    public int getRadius() {
        return rad;
    }

    public void setCenter(Point center) {
        centerX = center.getX();
        centerY = center.getY();
    }

    public void setRadius(int radius) {
        rad = radius;
    }

    public void moveTo(int x, int y) {
        centerX = x;
        centerY = y;
    }

    public void moveTo(Point point) {
        centerX = point.getX();
        centerY = point.getY();
    }

    public void moveRel(int dx, int dy) {
        centerX = centerX + dx;
        centerY = centerY + dy;
    }

    public void resize(double ratio) {
        rad = (int) (rad * ratio);
    }

    public double getArea() {
        return Math.PI * rad * rad;
    }

    public double getPerimeter() {
        return 2.0 * Math.PI * rad;
    }

    public boolean isInside(int x, int y) {
        int deltaX = x - centerX;
        int deltaY = y - centerY;
        return deltaX * deltaX + deltaY * deltaY <= rad * rad;
    }

    public boolean isInside(Point point) {
        return isInside(point.getX(), point.getY());
    }


    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Circle other = (Circle) obj;
        return centerX == other.centerX && centerY == other.centerY && rad == other.rad;
    }

    @Override
    public int hashCode() {
        return Objects.hash(centerX, centerY, rad);
    }
}
