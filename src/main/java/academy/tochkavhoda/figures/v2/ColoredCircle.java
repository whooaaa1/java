package academy.tochkavhoda.figures.v2;

import academy.tochkavhoda.iface.v2.Colored;

import java.util.Objects;

public class ColoredCircle extends Circle implements Colored {
    private int fillColor;

    public ColoredCircle(Point center, int radius, int color) {
        super(center, radius);
        fillColor = color;
    }

    public ColoredCircle(int xCenter, int yCenter, int radius, int color) {
        super(xCenter, yCenter, radius);
        fillColor = color;
    }

    public ColoredCircle(int radius, int color) {
        super(radius);
        fillColor = color;
    }

    public ColoredCircle(int color) {
        super(1);
        fillColor = color;
    }

    public ColoredCircle() {
        super();
        fillColor = 1;
    }

    public int getColor() {
        return fillColor;
    }

    public void setColor(int color) {
        fillColor = color;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        if (!super.equals(obj)) {
            return false;
        }
        ColoredCircle other = (ColoredCircle) obj;
        return fillColor == other.fillColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fillColor);
    }
}
