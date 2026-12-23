public class SaddlePoint {
    public static void main(String[] args) {

        int[][] matrix = {
            {3, 7, 8},
            {9, 11, 13},
            {15, 16, 17}
        };

        int n = 3;
        boolean found = false;

        for (int i = 0; i < n; i++) {

            int minCol = 0;

            // Find minimum element in the current row
            for (int j = 1; j < n; j++) {
                if (matrix[i][j] < matrix[i][minCol]) {
                    minCol = j;
                }
            }

            // Check whether it is maximum in its column
            boolean isMax = true;

            for (int k = 0; k < n; k++) {
                if (matrix[k][minCol] > matrix[i][minCol]) {
                    isMax = false;
                    break;
                }
            }

            // If both conditions are satisfied
            if (isMax) {
                System.out.println("Saddle Point: " + matrix[i][minCol]
                        + " at (Row " + (i + 1) + ", Col " + (minCol + 1) + ")");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}