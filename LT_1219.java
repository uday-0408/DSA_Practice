
public class LT_1219 {

    public int getMaximumGold(int[][] grid) {
        int max = 0;
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] != 0) {
                    int temp = temp(grid, i, j, "Start");
                    max = Math.max(max, temp);

                }
            }
        }
        return max;
    }

    int temp(int[][] grid, int r, int c, String path) {
        if (r < 0 || r >= grid.length || c < 0 || c >= grid[0].length || grid[r][c] == 0) {
            return 0;
        }
        // if (grid[r][c] == 0) {
        //     return 0;
        // }
        int gold = grid[r][c];
        System.out.println("r: " + r + " c: " + c + " gold: " + gold + " path: " + path);
        grid[r][c] = 0;
        printGrid(grid);
        int left = 0, right = 0, up = 0, down = 0;

        right = gold + temp(grid, r, c + 1, "right");

        left = gold + temp(grid, r, c - 1, "left");

        up = gold + temp(grid, r - 1, c, "up");

        down = gold + temp(grid, r + 1, c, "down");
// System.out.println("left: " + left + " right: " + right + " up: " + up + " down: " + down);
        // System.out.println("left: " + left + " right: " + right + " up: " + up + " down: " + down);
        grid[r][c] = gold;
        return Math.max(Math.max(left, right), Math.max(up, down));
    }

    void printGrid(int[][] grid) {
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                // System.out.print(grid[i][j] + " " + i + "" + j + " ");
                System.out.print(grid[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        LT_1219 lt = new LT_1219();
        int[][] grid = {{0, 6, 0}, {5, 8, 7}, {0, 9, 0}};
        int[][] grid1 = {{1, 0, 7}, {2, 0, 6}, {3, 4, 5}, {0, 3, 0}, {9, 0, 20}};

        // System.out.println(grid[0][0]);
        System.out.println(lt.getMaximumGold(grid1));

    }
}
