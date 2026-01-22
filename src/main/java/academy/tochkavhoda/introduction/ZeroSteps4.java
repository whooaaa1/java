package academy.tochkavhoda.introduction;

public class ZeroSteps4 {
    private ZeroSteps3 helper = new ZeroSteps3();

    public int min(int[][] matrix) {
        int minVal = Integer.MAX_VALUE;
        if (matrix.length == 0) {
            return minVal;
        }
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row].length > 0) {
                int rowMin = helper.min(matrix[row]);
                if (rowMin < minVal) {
                    minVal = rowMin;
                }
            }
        }
        return minVal;
    }

    public int max(int[][] matrix) {
        int maxVal = Integer.MIN_VALUE;
        if (matrix.length == 0) {
            return maxVal;
        }
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row].length > 0) {
                int rowMax = helper.max(matrix[row]);
                if (rowMax > maxVal) {
                    maxVal = rowMax;
                }
            }
        }
        return maxVal;
    }

    public boolean find(int[][] matrix, int value) {
        for (int row = 0; row < matrix.length; row++) {
            if (helper.find(matrix[row], value)) {
                return true;
            }
        }
        return false;
    }

    public boolean isSortedDescendant(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            if (!helper.isSortedDescendant(matrix[row])) {
                return false;
            }
        }
        return true;
    }

    public int hasNoZeroRows(int[][] matrix) {
        int cnt = 0;
        for (int row = 0; row < matrix.length; row++) {
            boolean hasZero = helper.find(matrix[row], 0);
            if (!hasZero) {
                cnt++;
            }
        }
        return cnt;
    }

    public boolean hasFullZeroRow(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            if (matrix[row].length == 0) {
                continue;
            }
            boolean allZeros = true;
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] != 0) {
                    allZeros = false;
                    break;
                }
            }
            if (allZeros) {
                return true;
            }
        }
        return false;
    }

    public boolean isSymmetric(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] != matrix[col][row]) {
                    return false;
                }
            }
        }
        return true;
    }

    public int mainDiagonalMax(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return Integer.MIN_VALUE;
        }
        int maxVal = matrix[0][0];
        for (int idx = 1; idx < matrix.length; idx++) {
            if (matrix[idx][idx] > maxVal) {
                maxVal = matrix[idx][idx];
            }
        }
        return maxVal;
    }

    public int mainDiagonalPositivesSum(int[][] matrix) {
        int total = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (col == row && matrix[row][col] > 0) {
                    total = total + matrix[row][col];
                }
            }
        }
        return total;
    }

    public int secondaryDiagonalMax(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return Integer.MIN_VALUE;
        }
        int size = matrix.length;
        int maxVal = matrix[0][size - 1];
        for (int idx = 1; idx < size; idx++) {
            int diagCol = size - 1 - idx;
            if (matrix[idx][diagCol] > maxVal) {
                maxVal = matrix[idx][diagCol];
            }
        }
        return maxVal;
    }

    public int secondaryDiagonalPositivesSum(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int total = 0;
        int size = matrix.length;
        for (int idx = 0; idx < size; idx++) {
            int diagCol = size - 1 - idx;
            if (matrix[idx][diagCol] > 0) {
                total = total + matrix[idx][diagCol];
            }
        }
        return total;
    }

    public int[][] matrixSum(int[][] matrix1, int[][] matrix2) {
        int rows = matrix1.length;
        int[][] resultMatrix = new int[rows][];
        for (int row = 0; row < rows; row++) {
            int cols = matrix1[row].length;
            resultMatrix[row] = new int[cols];
            for (int col = 0; col < cols; col++) {
                resultMatrix[row][col] = matrix1[row][col] + matrix2[row][col];
            }
        }
        return resultMatrix;
    }

    public void transpose(int[][] matrix) {
        for (int row = 0; row < matrix.length; row++) {
            for (int col = row + 1; col < matrix.length; col++) {
                int tmp = matrix[row][col];
                matrix[row][col] = matrix[col][row];
                matrix[col][row] = tmp;
            }
        }
    }

    public void interchange(int[][] matrix) {
        int row = 0;
        while (row < matrix.length - 1) {
            int[] tmp = matrix[row];
            matrix[row] = matrix[row + 1];
            matrix[row + 1] = tmp;
            row = row + 2;
        }
    }

    public int[] toLinearByRow(int[][] matrix) {
        int totalLen = 0;
        for (int row = 0; row < matrix.length; row++) {
            totalLen = totalLen + matrix[row].length;
        }
        int[] linearArray = new int[totalLen];
        int pos = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                linearArray[pos] = matrix[row][col];
                pos++;
            }
        }
        return linearArray;
    }

    public int[] toLinearByColumn(int[][] matrix) {
        int size = matrix.length;
        int totalLen = size * size;
        int[] linearArray = new int[totalLen];
        int pos = 0;
        for (int col = 0; col < size; col++) {
            for (int row = 0; row < size; row++) {
                linearArray[pos] = matrix[row][col];
                pos++;
            }
        }
        return linearArray;
    }

    public int[] toLinearByRowUpperTriangle(int[][] matrix) {
        int size = matrix.length;
        int totalLen = size * (size + 1) / 2;
        int[] linearArray = new int[totalLen];
        int pos = 0;
        for (int row = 0; row < size; row++) {
            for (int col = row; col < size; col++) {
                linearArray[pos] = matrix[row][col];
                pos++;
            }
        }
        return linearArray;
    }

    public int sumUntilNotFoundInRow(int[][] matrix, int barrier) {
        int total = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == barrier) {
                    break;
                }
                total = total + matrix[row][col];
            }
        }
        return total;
    }

    public int sumUntilNotFound(int[][] matrix, int barrier) {
        int total = 0;
        for (int row = 0; row < matrix.length; row++) {
            for (int col = 0; col < matrix[row].length; col++) {
                if (matrix[row][col] == barrier) {
                    return total;
                }
                total = total + matrix[row][col];
            }
        }
        return total;
    }
}
