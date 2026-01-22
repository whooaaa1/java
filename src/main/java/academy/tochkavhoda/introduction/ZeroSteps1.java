package academy.tochkavhoda.introduction;

public class ZeroSteps1 {


    public int sum(int x, int y) {
        int result = x + y;
        return result;
    }

    public int mul(int x, int y) {
        int result = x * y;
        return result;
    }

    public int div(int x, int y) {
        int result = x / y;
        return result;
    }

    public int mod(int x, int y) {
        int result = x % y;
        return result;
    }

    public boolean isEqual(int x, int y) {
        return x == y;
    }

    public boolean isGreater(int x, int y) {
        return x > y;
    }

    public double calculateTriangleSquare(int side1, int side2) {
        double area = 0.5 * side1 * side2;
        return area;
    }

    public double calculateTrianglePerimeter(int side1, int side2) {
        double hypotenuse = Math.sqrt((double) side1 * side1 + (double) side2 * side2);
        double perimeter = side1 + side2 + hypotenuse;
        return perimeter;
    }

    public int reverseNumber(int number) {
        int lastDigit = number % 10;
        int middleDigit = (number / 10) % 10;
        int firstDigit = number / 100;
        String reversed = "" + lastDigit + middleDigit + firstDigit;
        return Integer.parseInt(reversed);
    }

    public long calculate15Degree(int number) {
        long res = 1;
        int exponent = 15;
        for (int i = 0; i < exponent; i++) {
            res = res * number;
        }
        return res;
    }

    public boolean isInsideRect(int xLeft, int yTop, int xRight, int yBottom, int x, int y) {
        boolean insideHorizontally = x >= xLeft && x <= xRight;
        boolean insideVertically = y >= yTop && y <= yBottom;
        return insideHorizontally && insideVertically;
    }

    public double sqrtAbs(int number) {
        int absValue = Math.abs(number);
        return Math.sqrt(absValue);
    }

    public boolean isTriangleExist(int side1, int side2, int side3) {
        boolean cond1 = side1 + side2 > side3;
        boolean cond2 = side2 + side3 > side1;
        boolean cond3 = side1 + side3 > side2;
        return cond1 && cond2 && cond3;
    }

    public static int getDigitsProduction(int number) {
        int digit1 = number / 1000;
        int digit2 = (number / 100) % 10;
        int digit3 = (number / 10) % 10;
        int digit4 = number % 10;
        int product = digit1 * digit2 * digit3 * digit4;
        return product;
    }

    public boolean isCircleInsideSquare(int radius, int side) {
        int diameter = radius * 2;
        return diameter < side;
    }

    public char getCharByCode(short code) {
        char character = (char) code;
        return character;
    }

    public short getCodeByChar(char character) {
        short code = (short) character;
        return code;
    }

    public char getCharByCodeAndOffset(char ch, short offset) {
        int newCode = ch + offset;
        return (char) newCode;
    }

    public boolean isGreaterOrEqual(char ch1, char ch2) {
        int code1 = ch1;
        int code2 = ch2;
        return code1 >= code2;
    }

    public char getAverageChar(char ch1, char ch2) {
        int avgCode = (ch1 + ch2) / 2;
        return (char) avgCode;
    }

}
