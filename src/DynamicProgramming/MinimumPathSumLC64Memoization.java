package DynamicProgramming;
public class MinimumPathSumLC64Memoization {
    public static int minPathSum(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }

        return minPath(0, 0, m, n, grid, dp);
    }

    public static int minPath(int i, int j, int m, int n, int[][] grid, int[][] dp) {

        if(i >= m || j >= n) return Integer.MAX_VALUE;

        if(i == m-1 && j == n-1) return grid[i][j];
        if(dp[i][j] != -1) return dp[i][j];

        int right = minPath(i, j+1, m, n, grid,dp);
        int down = minPath(i+1, j, m, n, grid,dp);

        return dp[i][j] = grid[i][j] + Math.min(right, down);
    }

    public static void main(String[] args) {
        int[][] arr = {{1,3,1},{1,5,1},{4,2,1}};
        System.out.println(minPathSum(arr));
    }
}