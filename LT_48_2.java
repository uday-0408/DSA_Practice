class LT_48_2 {
    public void rotate(int[][] matrix) {
        int n = matrix.length;

        // Step 1: Transpose the matrix
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i > j) {
                    // swap matrix[i][j] and matrix[j][i]
                    int temp = matrix[i][j];
                    matrix[i][j] = matrix[j][i];
                    matrix[j][i] = temp;
                    printMatrix(matrix);
                }
            }
        }

        System.out.println("After Transpose:");
        printMatrix(matrix);

        // Step 2: Reverse each row
        for (int r = 0; r < n; r++) {
            for (int c = 0; c < n / 2; c++) {
                // swap matrix[r][c] and matrix[r][n - 1 - c]
                int temp = matrix[r][c];
                matrix[r][c] = matrix[r][n - 1 - c];
                matrix[r][n - 1 - c] = temp;
                
            }
        }

        System.out.println("After Row Reversal:");
        printMatrix(matrix);
    }

    // Helper function to print the matrix
    private void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
        System.out.println(); // Empty line for better readability
    }

    public static void main(String[] args) {
        LT_48_2 sol = new LT_48_2();
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        sol.rotate(matrix);
    }
}
