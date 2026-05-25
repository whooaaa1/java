package academy.tochkavhoda.figures.v3;

import academy.tochkavhoda.colors.v3.Color;
import academy.tochkavhoda.colors.v3.ColorErrorCode;
import academy.tochkavhoda.colors.v3.ColorException;
import academy.tochkavhoda.iface.v3.Colored;

import java.util.Objects;

public class ColoredCircle extends Circle implements Colored {
    private Color fillColor;

    public ColoredCircle(Point center, int radius, Color color) throws ColorException {
        super(center, radius);
        setColor(color);
    }

    public ColoredCircle(Point center, int radius, String colorString) throws ColorException {
        this(center, radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(int xCenter, int yCenter, int radius, Color color) throws ColorException {
        super(xCenter, yCenter, radius);
        setColor(color);
    }

    public ColoredCircle(int xCenter, int yCenter, int radius, String colorString) throws ColorException {
        this(xCenter, yCenter, radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(int radius, Color color) throws ColorException {
        super(radius);
        setColor(color);
    }

    public ColoredCircle(int radius, String colorString) throws ColorException {
        this(radius, Color.colorFromString(colorString));
    }

    public ColoredCircle(Color color) throws ColorException {
        super(1);
        setColor(color);
    }

    public ColoredCircle(String colorString) throws ColorException {
        this(Color.colorFromString(colorString));
    }

    public ColoredCircle() throws ColorException {
        super();
        setColor(Color.RED);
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
