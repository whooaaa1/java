package academy.tochkavhoda.figures.v2;

public class CircleFactory {
    private static int counter = 0;

    public static Circle createCircle(Point center, int radius) {
        counter = counter + 1;
        Circle newCircle = new Circle(center, radius);
        return newCircle;
    }

    public static int getCircleCount() {
        return counter;
    }

    public static void reset() {
        counter = 0;
    }
}
