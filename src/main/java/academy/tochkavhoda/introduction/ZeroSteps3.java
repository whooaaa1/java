package academy.tochkavhoda.introduction;

import java.util.Arrays;

public class ZeroSteps3 {
    public int sum(int[] array) {
        int total = 0;
        for (int idx = 0; idx < array.length; idx++) {
            total = total + array[idx];
        }
        return total;
    }

    public int mul(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        int product = 1;
        for (int idx = 0; idx < array.length; idx++) {
            product = product * array[idx];
        }
        return product;
    }

    public int min(int[] array) {
        if (array.length == 0) {
            return Integer.MAX_VALUE;
        }
        int minVal = array[0];
        for (int idx = 1; idx < array.length; idx++) {
            if (array[idx] < minVal) {
                minVal = array[idx];
            }
        }
        return minVal;
    }

    public int max(int[] array) {
        if (array.length == 0) {
            return Integer.MIN_VALUE;
        }
        int maxVal = array[0];
        for (int idx = 1; idx < array.length; idx++) {
            if (array[idx] > maxVal) {
                maxVal = array[idx];
            }
        }
        return maxVal;
    }

    public double average(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        double total = 0.0;
        for (int idx = 0; idx < array.length; idx++) {
            total = total + array[idx];
        }
        return total / array.length;
    }

    public boolean isSortedDescendant(int[] array) {
        if (array.length <= 1) {
            return true;
        }
        int idx = 0;
        while (idx < array.length - 1) {
            if (array[idx] <= array[idx + 1]) {
                return false;
            }
            idx++;
        }
        return true;
    }

    public void cube(int[] array) {
        for (int idx = 0; idx < array.length; idx++) {
            int val = array[idx];
            array[idx] = val * val * val;
        }
    }

    public boolean find(int[] array, int value) {
        for (int idx = 0; idx < array.length; idx++) {
            if (array[idx] == value) {
                return true;
            }
        }
        return false;
    }

    public void reverse(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int tmp = array[left];
            array[left] = array[right];
            array[right] = tmp;
            left = left + 1;
            right = right - 1;
        }
    }

    public int[] reverseForPalidrom(int[] array) {
        int left = 0;
        int right = array.length - 1;
        while (left < right) {
            int tmp = array[left];
            array[left] = array[right];
            array[right] = tmp;
            left++;
            right--;
        }
        return array;
    }

    public boolean isPalindrome(int[] array) {
        int[] copy = Arrays.copyOf(array, array.length);
        int[] reversed = reverseForPalidrom(copy);
        return Arrays.equals(array, reversed);
    }

    public void replaceBySquare(int[] array) {
        int idx = 0;
        while (idx < array.length) {
            if (array[idx] == 0) {
                return;
            }
            int val = array[idx];
            array[idx] = val * val;
            idx++;
        }
    }

    public int mulNonZero(int[] array) {
        if (array.length == 0) {
            return 0;
        }
        int product = 1;
        for (int idx = 0; idx < array.length; idx++) {
            if (array[idx] != 0) {
                product = product * array[idx];
            }
        }
        return product;
    }

    public boolean allPositive(int[] array) {
        if (array.length == 0) {
            return false;
        }
        for (int idx = 0; idx < array.length; idx++) {
            if (array[idx] <= 0) {
                return false;
            }
        }
        return true;
    }

    public boolean allEqual(int[] array) {
        if (array.length <= 1) {
            return true;
        }
        int firstVal = array[0];
        for (int idx = 1; idx < array.length; idx++) {
            if (array[idx] != firstVal) {
                return false;
            }
        }
        return true;
    }

    public int greaterThanNeighbours(int[] array) {
        for (int idx = 1; idx < array.length - 1; idx++) {
            if (array[idx] > array[idx - 1] && array[idx] > array[idx + 1]) {
                return idx;
            }
        }
        return -1;
    }

    public boolean neighboursAverage(double[] array) {
        for (int idx = 1; idx < array.length - 1; idx++) {
            double avg = (array[idx - 1] + array[idx + 1]) / 2.0;
            if (array[idx] == avg) {
                return true;
            }
        }
        return false;
    }

    public int sumBetween2Zeros(int[] array) {
        int firstIdx = -1;
        int secondIdx = -1;

        for (int idx = 0; idx < array.length; idx++) {
            if (array[idx] == 0) {
                if (firstIdx == -1) {
                    firstIdx = idx;
                } else {
                    secondIdx = idx;
                    break;
                }
            }
        }

        if (firstIdx == -1 || secondIdx == -1) {
            return 0;
        }

        int total = 0;
        for (int idx = firstIdx + 1; idx < secondIdx; idx++) {
            total = total + array[idx];
        }
        return total;
    }

    public int sameAtPosition(int[] array1, int[] array2) {
        int cnt = 0;
        int minLen = array1.length < array2.length ? array1.length : array2.length;
        for (int idx = 0; idx < minLen; idx++) {
            if (array1[idx] == array2[idx]) {
                cnt++;
            }
        }
        return cnt;
    }

    public boolean bothZeroAtPosition(int[] array1, int[] array2) {
        int minLen = array1.length < array2.length ? array1.length : array2.length;
        for (int idx = 0; idx < minLen; idx++) {
            if (array1[idx] == 0 && array2[idx] == 0) {
                return true;
            }
        }
        return false;
    }

    public void accumulatedSum(int[] array) {
        for (int idx = 1; idx < array.length; idx++) {
            array[idx] = array[idx - 1] + array[idx];
        }
    }

    public int[] mergeArrays(int[] array1, int[] array2) {
        int totalLen = array1.length + array2.length;
        int[] merged = new int[totalLen];
        int idx1 = 0;
        int idx2 = 0;
        int pos = 0;
        while (idx1 < array1.length && idx2 < array2.length) {
            if (array1[idx1] <= array2[idx2]) {
                merged[pos] = array1[idx1];
                idx1++;
            } else {
                merged[pos] = array2[idx2];
                idx2++;
            }
            pos++;
        }
        while (idx1 < array1.length) {
            merged[pos] = array1[idx1];
            idx1++;
            pos++;
        }
        while (idx2 < array2.length) {
            merged[pos] = array2[idx2];
            idx2++;
            pos++;
        }
        return merged;
    }

    public int insideCircle(int[] x, int[] y, int radius) {
        int cnt = 0;
        int radiusSq = radius * radius;
        for (int idx = 0; idx < x.length; idx++) {
            int distSq = x[idx] * x[idx] + y[idx] * y[idx];
            if (distSq <= radiusSq) {
                cnt++;
            }
        }
        return cnt;
    }

    public double scalarProduct(double[] array1, double[] array2) {
        double result = 0.0;
        for (int idx = 0; idx < array1.length; idx++) {
            result = result + array1[idx] * array2[idx];
        }
        return result;
    }
}
