package DynamicProgramming;
public class MinimumPathSumLc64Recursion {
    public static int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        return minPath(0, 0, m, n, grid);
    }

    public static int minPath(int i, int j, int m, int n, int[][] grid) {

        if(i >= m || j >= n) return Integer.MAX_VALUE;

        if(i == m-1 && j == n-1) return grid[i][j];

        int right = minPath(i, j+1, m, n, grid);
        int down = minPath(i+1, j, m, n, grid);

        return grid[i][j] + Math.min(right, down);
    }

    public static void main(String[] args) {
        int[][] arr = {{1,3,1},{1,5,1},{4,2,1}};
        System.out.println(minPathSum(arr));
    }
}