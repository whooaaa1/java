package academy.tochkavhoda.introduction;

import java.util.Random;

public class ZeroSteps2 {
    public static void main(String[] args) {
    }

    public int sumSquares(int count) {
        int total = 0;
        for (int num = 1; num <= count; num++) {
            total = total + num * num;
        }
        return total;
    }

    public int sumOdds(int count) {
        int total = 0;
        int num = 1;
        while (num <= count) {
            if (num % 2 == 1) {
                total = total + num;
            }
            num++;
        }
        return total;
    }

    public double sumInverses(int count) {
        double total = 0.0;
        for (int num = 1; num <= count; num++) {
            total = total + 1.0 / num;
        }
        return total;
    }

    public long factorial(int count) {
        long result = 1;
        for (int num = 2; num <= count; num++) {
            result = result * num;
        }
        return result;
    }

    public int prodDigits(int value) {
        int product = 1;
        int remaining = value;
        while (remaining > 0) {
            int digit = remaining % 10;
            product = product * digit;
            remaining = remaining / 10;
        }
        return product;
    }

    public int fibonacci(int number) {
        if (number <= 0) {
            return 0;
        }
        if (number == 1) {
            return 1;
        }
        int prev = 0;
        int curr = 1;
        for (int idx = 2; idx <= number; idx++) {
            int next = prev + curr;
            prev = curr;
            curr = next;
        }
        return curr;
    }

    public long sum2Powers(int max) {
        long total = 0;
        long powerOf2 = 1;
        int idx = 0;
        while (idx <= max) {
            total = total + powerOf2;
            powerOf2 = powerOf2 * 2;
            idx++;
        }
        return total;
    }

    public int sumSquaresWithBarrier(int count, int barrier) {
        int total = 0;
        for (int num = 1; num <= count; num++) {
            if (total >= barrier) {
                continue;
            }
            total = total + num * num;
        }
        return total;
    }

    public int sumPairProd(int count1, int count2) {
        int total = 0;
        int idx1 = 1;
        while (idx1 <= count1) {
            int idx2 = 1;
            while (idx2 <= count2) {
                total = total + idx1 * idx2;
                idx2++;
            }
            idx1++;
        }
        return total;
    }

    public int sumPairProdWithBarrier(int count1, int count2, int barrier) {
        int total = 0;
        for (int idx1 = 1; idx1 <= count1; idx1++) {
            for (int idx2 = 1; idx2 <= count2; idx2++) {
                int prod = idx1 * idx2;
                if (prod < barrier) {
                    total = total + prod;
                }
            }
        }
        return total;
    }

    public double sumInversePairProd(int count1, int count2) {
        double total = 0.0;
        for (int idx1 = 1; idx1 <= count1; idx1++) {
            for (int idx2 = 1; idx2 <= count2; idx2++) {
                int prod = idx1 * idx2;
                total = total + 1.0 / prod;
            }
        }
        return total;
    }

    public int sumTripleProd(int count1, int count2, int count3) {
        int total = 0;
        for (int idx1 = 1; idx1 <= count1; idx1++) {
            for (int idx2 = 1; idx2 <= count2; idx2++) {
                for (int idx3 = 1; idx3 <= count3; idx3++) {
                    total = total + idx1 * idx2 * idx3;
                }
            }
        }
        return total;
    }

    public double calculateE() {
        double result = 1.0;
        double term = 1.0;
        int divisor = 1;
        while (term >= 1E-6) {
            term = term / divisor;
            result = result + term;
            divisor = divisor + 1;
        }
        return result;
    }

    public double calculatePi() {
        double total = 0.0;
        double term = 1.0;
        int sign = 1;
        int denom = 1;
        while (term >= 1E-8) {
            term = 1.0 / denom;
            total = total + sign * term;
            sign = -sign;
            denom = denom + 2;
        }
        return 4.0 * total;
    }


    public double calculateCircleSquare(double length, int count) {
        double rad = length / 2.0;
        Random rng = new Random();
        double cX = rad;
        double cY = rad;
        int insideCount = 0;
        for (int idx = 0; idx <= count; idx++) {
            double px = rng.nextDouble(0.0, length);
            double py = rng.nextDouble(0.0, length);
            double dx = px - cX;
            double dy = py - cY;
            double dist = Math.sqrt(dx * dx + dy * dy);
            if (dist <= rad) {
                insideCount++;
            }
        }
        double area = length * length * insideCount / count;
        return area;
    }

}
