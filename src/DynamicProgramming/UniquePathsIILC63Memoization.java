package DynamicProgramming;
public class UniquePathsIILC63Memoization {
    public static int uniquePathsWithObstacles(int[][] obs) {
        int m = obs.length;
        int n = obs[0].length;
        int[][] dp = new int[m][n];

        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                dp[i][j] = -1;
            }
        }

        return ways(0, 0, m, n, obs, dp);
    }
    public static int ways(int i, int j, int m, int n, int[][] grid, int[][] dp){
        if(i >= m || j >= n) return 0;
        if(grid[i][j] == 1) return 0;
        if(i == m-1 && j == n-1) return 1;

        if(dp[i][j] != -1) return dp[i][j];

        return dp[i][j] = ways(i, j+1, m, n, grid, dp) + ways(i+1, j, m, n, grid, dp);
    }

    public static void main(String[] args) {
        int[][] grid = {{0,0,0},{0,1,0},{0,0,0}};
        System.out.println(uniquePathsWithObstacles(grid));
    }
}