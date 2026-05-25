package academy.tochkavhoda.misc.v3;

import academy.tochkavhoda.iface.v3.HasArea;
import academy.tochkavhoda.iface.v3.Stretchable;

import java.util.Objects;

public class Plot implements HasArea, Stretchable {
    private int plotWidth;
    private int plotHeight;

    public Plot(int width, int height) {
        plotWidth = width;
        plotHeight = height;
    }

    public int getWidth() {
        return plotWidth;
    }

    public int getHeight() {
        return plotHeight;
    }

    public void resize(double ratio) {
        plotWidth = (int) (plotWidth * ratio);
        plotHeight = (int) (plotHeight * ratio);
    }

    public void stretch(double xRatio, double yRatio) {
        plotWidth = (int) (plotWidth * xRatio);
        plotHeight = (int) (plotHeight * yRatio);
    }

    public double getArea() {
        return (double) plotWidth * plotHeight;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Plot other = (Plot) obj;
        return plotWidth == other.plotWidth && plotHeight == other.plotHeight;
    }

    @Override
    public int hashCode() {
        return Objects.hash(plotWidth, plotHeight);
    }
}
