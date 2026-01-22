package academy.tochkavhoda.figures.v1;

import java.util.Objects;

public class Rectangle {
    private int leftX;
    private int topY;
    private int rightX;
    private int bottomY;

    public Rectangle(Point leftTop, Point rightBottom) {
        leftX = leftTop.getX();
        topY = leftTop.getY();
        rightX = rightBottom.getX();
        bottomY = rightBottom.getY();
    }

    public Rectangle(int xLeft, int yTop, int xRight, int yBottom) {
        leftX = xLeft;
        topY = yTop;
        rightX = xRight;
        bottomY = yBottom;
    }

    public Rectangle(int length, int width) {
        leftX = 0;
        topY = -width;
        rightX = length;
        bottomY = 0;
    }

    public Rectangle() {
        this(0, -1, 1, 0);
    }

    public Point getTopLeft() {
        return new Point(leftX, topY);
    }

    public Point getBottomRight() {
        return new Point(rightX, bottomY);
    }

    public void setTopLeft(Point topLeft) {
        leftX = topLeft.getX();
        topY = topLeft.getY();
    }

    public void setBottomRight(Point bottomRight) {
        rightX = bottomRight.getX();
        bottomY = bottomRight.getY();
    }

    public int getLength() {
        return rightX - leftX;
    }

    public int getWidth() {
        return bottomY - topY;
    }

    public void moveTo(int x, int y) {
        int len = getLength();
        int wid = getWidth();
        leftX = x;
        topY = y;
        rightX = x + len;
        bottomY = y + wid;
    }

    public void moveTo(Point point) {
        moveTo(point.getX(), point.getY());
    }

    public void moveRel(int dx, int dy) {
        leftX = leftX + dx;
        topY = topY + dy;
        rightX = rightX + dx;
        bottomY = bottomY + dy;
    }

    public void resize(double ratio) {
        int scaledLength = (int) (getLength() * ratio);
        int scaledWidth = (int) (getWidth() * ratio);
        rightX = leftX + scaledLength;
        bottomY = topY + scaledWidth;
    }

    public void stretch(double xRatio, double yRatio) {
        int scaledLength = (int) (getLength() * xRatio);
        int scaledWidth = (int) (getWidth() * yRatio);
        rightX = leftX + scaledLength;
        bottomY = topY + scaledWidth;
    }

    public double getArea() {
        return (double) getLength() * getWidth();
    }

    public double getPerimeter() {
        return 2.0 * getLength() + 2.0 * getWidth();
    }

    public boolean isInside(int x, int y) {
        boolean inHorizontal = x >= leftX && x <= rightX;
        boolean inVertical = y >= topY && y <= bottomY;
        return inHorizontal && inVertical;
    }

    public boolean isInside(Point point) {
        return isInside(point.getX(), point.getY());
    }

    public boolean isIntersects(Rectangle rectangle) {
        boolean noOverlap = rectangle.rightX < leftX || rectangle.leftX > rightX ||
                rectangle.bottomY < topY || rectangle.topY > bottomY;
        return !noOverlap;
    }

    public boolean isInside(Rectangle rectangle) {
        boolean horizontallyInside = rectangle.leftX >= leftX && rectangle.rightX <= rightX;
        boolean verticallyInside = rectangle.topY >= topY && rectangle.bottomY <= bottomY;
        return horizontallyInside && verticallyInside;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Rectangle other = (Rectangle) obj;
        return leftX == other.leftX && topY == other.topY && rightX == other.rightX && bottomY == other.bottomY;
    }

    @Override
    public int hashCode() {
        return Objects.hash(leftX, topY, rightX, bottomY);
    }
}
