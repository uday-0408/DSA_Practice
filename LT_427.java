class Node {
    public boolean val;
    public boolean isLeaf;
    public Node topLeft;
    public Node topRight;
    public Node bottomLeft;
    public Node bottomRight;

    public Node() {
        this.val = false;
        this.isLeaf = false;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = null;
        this.topRight = null;
        this.bottomLeft = null;
        this.bottomRight = null;
    }

    public Node(boolean val, boolean isLeaf, Node topLeft, Node topRight, Node bottomLeft, Node bottomRight) {
        this.val = val;
        this.isLeaf = isLeaf;
        this.topLeft = topLeft;
        this.topRight = topRight;
        this.bottomLeft = bottomLeft;
        this.bottomRight = bottomRight;
    }
}

public class LT_427 {
    public Node construct(int[][] grid) {
        return build(grid, 0, 0, grid.length - 1, grid[0].length - 1);
    }

    public Node build(int[][] grid, int r1, int c1, int r2, int c2) {
        boolean same = true;
        int val = grid[r1][c1];
        for (int i = r1; i <= r2; i++) {
            for (int j = c1; j <= c2; j++) {
                if (grid[i][j] != val) {
                    same = false;
                    break;
                }
            }
        }
        if (same) {
            return new Node(val == 1, true);
        }
        int midRow = (r1 + r2) / 2;
        int midCol = (c1 + c2) / 2;
        Node topLeft = build(grid, r1, c1, midRow, midCol);
        Node topRight = build(grid, r1, midCol + 1, midRow, c2);
        Node bottomLeft = build(grid, midRow + 1, c1, r2, midCol);
        Node bottomRight = build(grid, midRow + 1, midCol + 1, r2, c2);

        return new Node(false, false, topLeft, topRight, bottomLeft, bottomRight);
    }
}
