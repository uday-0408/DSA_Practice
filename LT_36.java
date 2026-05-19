
import java.util.HashSet;

public class LT_36 {

    public boolean isValidSudoku(char[][] board) {
        // Traverse Rows
        for (int i = 0; i < board.length; i++) {
            HashSet<Integer> rows = new HashSet<>();
            for (int j = 0; j < board[i].length; j++) {
                int value = (board[i][j] != ".".charAt(0)) ? board[i][j] - '0' : 0;
                if (rows.contains(value) && value != 0) {
                    return false;
                } else {
                    rows.add(value);
                }
            }
            printRow(i, rows); // ✅ Print each row after traversing it
        }

        // Traverse Columns
        for (int j = 0; j < board[0].length; j++) {
            HashSet<Integer> cols = new HashSet<>();
            for (int i = 0; i < board.length; i++) {
                int value = (board[i][j] != ".".charAt(0)) ? board[i][j] - '0' : 0;
                if (cols.contains(value) && value != 0) {
                    return false;
                } else {
                    cols.add(value);
                }
            }
            printCols(j, cols); // ✅ Print each column after traversing it
        }

        // Traverse Boxes (3x3)
        HashSet<Integer>[] boxes = new HashSet[9];
        for (int i = 0; i < 9; i++) {
            boxes[i] = new HashSet<>();
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }

                int value = board[i][j] - '0';
                int boxIndex = (i / 3) * 3 + (j / 3);

                if (boxes[boxIndex].contains(value)) {
                    return false;
                } else {
                    boxes[boxIndex].add(value);
                }

                // ✅ This ensures we print boxes only when one full box is processed
                if ((i + 1) % 3 == 0 && (j + 1) % 3 == 0) {
                    printBox(boxIndex, boxes[boxIndex]);
                }
            }
        }

        return true;
    }

    // ✅ Print ROWS after processing one full row
    void printRow(int rowIndex, HashSet<Integer> row) {
        System.out.println("Row " + (rowIndex + 1) + ": ");
        for (Integer i : row) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ✅ Print COLUMNS after processing one full column
    void printCols(int colIndex, HashSet<Integer> col) {
        System.out.println("Column " + (colIndex + 1) + ": ");
        for (Integer i : col) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ✅ Print BOXES after processing one full 3x3 box
    void printBox(int boxIndex, HashSet<Integer> box) {
        System.out.println("Box " + (boxIndex + 1) + ": ");
        for (Integer i : box) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        char[][] board = {
            {'5', '3', '.', '.', '7', '.', '.', '.', '.'},
            {'6', '.', '.', '1', '9', '5', '.', '.', '.'},
            {'.', '9', '8', '.', '.', '.', '.', '6', '.'},
            {'8', '.', '.', '.', '6', '.', '.', '.', '3'},
            {'4', '.', '.', '8', '.', '3', '.', '.', '1'},
            {'7', '.', '.', '.', '2', '.', '.', '.', '6'},
            {'.', '6', '.', '.', '.', '.', '2', '8', '.'},
            {'.', '.', '.', '4', '1', '9', '.', '.', '5'},
            {'.', '.', '.', '.', '8', '.', '.', '7', '9'}
        };
        LT_36 lt = new LT_36();
        System.out.println("Is the Sudoku Valid? " + lt.isValidSudoku(board));
    }
}
