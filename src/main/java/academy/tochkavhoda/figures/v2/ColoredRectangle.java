package academy.tochkavhoda.figures.v2;

import academy.tochkavhoda.iface.v2.Colored;

import java.util.Objects;

public class ColoredRectangle extends Rectangle implements Colored {
    private int fillColor;

    public ColoredRectangle(Point leftTop, Point rightBottom, int color) {
        super(leftTop, rightBottom);
        fillColor = color;
    }

    public ColoredRectangle(int xLeft, int yTop, int xRight, int yBottom, int color) {
        super(xLeft, yTop, xRight, yBottom);
        fillColor = color;
    }

    public ColoredRectangle(int length, int width, int color) {
        super(length, width);
        fillColor = color;
    }

    public ColoredRectangle(int color) {
        super(1, 1);
        fillColor = color;
    }

    public ColoredRectangle() {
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
        ColoredRectangle other = (ColoredRectangle) obj;
        return fillColor == other.fillColor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), fillColor);
    }
}
