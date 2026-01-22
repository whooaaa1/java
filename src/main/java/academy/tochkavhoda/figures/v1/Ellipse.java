package academy.tochkavhoda.figures.v1;

import java.util.Objects;

public class Ellipse {
    private int centerX;
    private int centerY;
    private int axisX;
    private int axisY;

    public Ellipse(Point center, int xAxis, int yAxis) {
        centerX = center.getX();
        centerY = center.getY();
        axisX = xAxis;
        axisY = yAxis;
    }

    public Ellipse(int xCenter, int yCenter, int xAxis, int yAxis) {
        centerX = xCenter;
        centerY = yCenter;
        axisX = xAxis;
        axisY = yAxis;
    }

    public Ellipse(int xAxis, int yAxis) {
        centerX = 0;
        centerY = 0;
        axisX = xAxis;
        axisY = yAxis;
    }

    public Ellipse() {
        this(0, 0, 1, 1);
    }

    public Point getCenter() {
        return new Point(centerX, centerY);
    }

    public int getXAxis() {
        return axisX;
    }

    public int getYAxis() {
        return axisY;
    }

    public void setXAxis(int xAxis) {
        axisX = xAxis;
    }

    public void setYAxis(int yAxis) {
        axisY = yAxis;
    }

    public void setCenter(Point center) {
        centerX = center.getX();
        centerY = center.getY();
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
        axisX = (int) (axisX * ratio);
        axisY = (int) (axisY * ratio);
    }

    public void stretch(double xRatio, double yRatio) {
        axisX = (int) (axisX * xRatio);
        axisY = (int) (axisY * yRatio);
    }

    public double getArea() {
        double semiAxisA = axisX / 2.0;
        double semiAxisB = axisY / 2.0;
        return Math.PI * semiAxisA * semiAxisB;
    }

    public double getPerimeter() {
        double axisXSquared = axisX * axisX;
        double axisYSquared = axisY * axisY;
        return 2.0 * Math.PI * Math.sqrt((axisXSquared + axisYSquared) / 8.0);
    }

    public boolean isInside(int x, int y) {
        double semiAxisA = axisX / 2.0;
        double semiAxisB = axisY / 2.0;
        double dx = x - centerX;
        double dy = y - centerY;
        return (dx * dx) / (semiAxisA * semiAxisA) + (dy * dy) / (semiAxisB * semiAxisB) <= 1.0;
    }

    public boolean isInside(Point point) {
        return isInside(point.getX(), point.getY());
    }


    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Ellipse other = (Ellipse) obj;
        return centerX == other.centerX && centerY == other.centerY && axisX == other.axisX && axisY == other.axisY;
    }

    @Override
    public int hashCode() {
        return Objects.hash(centerX, centerY, axisX, axisY);
    }
}
