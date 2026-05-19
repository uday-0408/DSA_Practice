from typing import List


class Solution:
    def numMagicSquaresInside(self, grid: List[List[int]]) -> int:
        print("\n===== 🔥 New Grid Received 🔥 =====")
        for row in grid:
            print(row)
        print("=================================\n")
        print("🔍 Starting numMagicSquaresInside")
        max_row = len(grid) - 3
        max_col = len(grid[0]) - 3
        print(
            f"Grid size: {len(grid)}x{len(grid[0])} | max_row={max_row}, max_col={max_col}"
        )

        if max_row < 0 and max_col < 0:
            print("❌ Grid too small for any 3x3 subgrid")
            return 0

        curr_row = 0
        curr_col = 0
        count = 0
        still_left = True

        while still_left:
            print(f"\n➡️ Checking sub-grid at position (row={curr_row}, col={curr_col})")

            sub_grid = [
                [
                    grid[curr_row][curr_col],
                    grid[curr_row][curr_col + 1],
                    grid[curr_row][curr_col + 2],
                ],
                [
                    grid[curr_row + 1][curr_col],
                    grid[curr_row + 1][curr_col + 1],
                    grid[curr_row + 1][curr_col + 2],
                ],
                [
                    grid[curr_row + 2][curr_col],
                    grid[curr_row + 2][curr_col + 1],
                    grid[curr_row + 2][curr_col + 2],
                ],
            ]

            print("🧩 Current sub-grid:")
            for r in sub_grid:
                print(r)

            magic = self.isMagic(sub_grid)
            print(f"🔎 isMagic returned: {magic}")

            if magic == 1:
                count += 1
                print("✨ Found magic square! Current count =", count)

            # ⚠️ Debug condition for traversal
            print(
                f"curr_col={curr_col}, max_col={max_col}, curr_row={curr_row}, max_row={max_row}"
            )

            # MOVE WINDOW
            if curr_col < max_col:
                curr_col += 1
                print("➡️ Moving right →")
            elif curr_row < max_row:
                curr_col = 0
                curr_row += 1
                print("⬇️ Moving down ↓ and reset col to 0")
            else:
                print("🛑 No more sub-grids left")
                still_left = False

        print("\n🏁 Finished! Total magic squares found:", count)
        return count

    def isMagic(self, grid: List[List[int]]) -> int:
        print("  🔍 Checking isMagic...")

        # Check rows
        sum_r = 0
        set_of_nums = set()
        for idx, row in enumerate(grid):
            row_sum = sum(row)
            set_of_nums.update(row)
            print(f"    Row {idx} sum = {row_sum}")
            if sum_r == 0:
                sum_r = row_sum
            elif row_sum != sum_r:
                print("    ❌ Row sum mismatch")
                return -1

        # Check columns
        col_sums = [
            grid[0][0] + grid[1][0] + grid[2][0],
            grid[0][1] + grid[1][1] + grid[2][1],
            grid[0][2] + grid[1][2] + grid[2][2],
        ]
        print("    Column sums =", col_sums)

        if not (col_sums[0] == col_sums[1] == col_sums[2] == sum_r):
            print("    ❌ Column sum mismatch")
            return -1
        if len(set_of_nums) != 9:
            print("    ❌ Numbers are not all unique from 1 to 9")
            return -1
        for i in set_of_nums:
            if i > 9 or i < 1:
                print("    ❌ Not All Numbers Are from 1 to 9")
                return -1
        if grid[1][1] != 5:
            return 1

        print("  ✅ Passed sum checks")
        return 1


# Test Code
test_cases = [
    ([[4, 3, 8, 4], [9, 5, 1, 9], [2, 7, 6, 2]], 1),
    ([[8]], 0),
    ([[10, 3, 5], [1, 6, 11], [7, 9, 2]], 0),
]

sol = Solution()
for i, (grid, expected) in enumerate(test_cases, 1):
    print("\n===========================")
    print(f"🧪 Starting Test {i}")
    result = sol.numMagicSquaresInside(grid)
    print(
        f"Test {i}: {'PASS' if result == expected else 'FAIL'} (Output: {result}, Expected: {expected})"
    )
