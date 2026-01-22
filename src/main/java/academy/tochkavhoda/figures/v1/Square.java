package academy.tochkavhoda.figures.v1;

import java.util.Objects;

public class Square {
    private int leftX;
    private int topY;
    private int side;

    public Square(Point leftTop, int size) {
        leftX = leftTop.getX();
        topY = leftTop.getY();
        side = size;
    }

    public Square(int xLeft, int yTop, int size) {
        leftX = xLeft;
        topY = yTop;
        side = size;
    }

    public Square(int size) {
        leftX = 0;
        topY = -size;
        side = size;
    }

    public Square() {
        leftX = 0;
        topY = -1;
        side = 1;
    }

    public Point getTopLeft() {
        return new Point(leftX, topY);
    }

    public Point getBottomRight() {
        int rightX = leftX + side;
        int bottomY = topY + side;
        return new Point(rightX, bottomY);
    }

    public void setTopLeft(Point topLeft) {
        leftX = topLeft.getX();
        topY = topLeft.getY();
    }

    public int getLength() {
        return side;
    }

    public void moveTo(int x, int y) {
        leftX = x;
        topY = y;
    }

    public void moveTo(Point point) {
        leftX = point.getX();
        topY = point.getY();
    }

    public void moveRel(int dx, int dy) {
        leftX = leftX + dx;
        topY = topY + dy;
    }

    public void resize(double ratio) {
        side = (int) (side * ratio);
    }

    public double getArea() {
        return (double) side * side;
    }

    public double getPerimeter() {
        return 4.0 * side;
    }

    public boolean isInside(int x, int y) {
        int rightX = leftX + side;
        int bottomY = topY + side;
        boolean insideX = x >= leftX && x <= rightX;
        boolean insideY = y >= topY && y <= bottomY;
        return insideX && insideY;
    }

    public boolean isInside(Point point) {
        return isInside(point.getX(), point.getY());
    }

    public boolean isIntersects(Square square) {
        int thisRightX = leftX + side;
        int thisBottomY = topY + side;
        int otherRightX = square.leftX + square.side;
        int otherBottomY = square.topY + square.side;

        boolean noOverlap = otherRightX < leftX || square.leftX > thisRightX ||
                otherBottomY < topY || square.topY > thisBottomY;
        return !noOverlap;
    }

    public boolean isInside(Square square) {
        int thisRightX = leftX + side;
        int thisBottomY = topY + side;
        int otherRightX = square.leftX + square.side;
        int otherBottomY = square.topY + square.side;

        boolean insideHorizontally = square.leftX >= leftX && otherRightX <= thisRightX;
        boolean insideVertically = square.topY >= topY && otherBottomY <= thisBottomY;
        return insideHorizontally && insideVertically;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Square other = (Square) obj;
        return leftX == other.leftX && topY == other.topY && side == other.side;
    }

    @Override
    public int hashCode() {
        return Objects.hash(leftX, topY, side);
    }
}
