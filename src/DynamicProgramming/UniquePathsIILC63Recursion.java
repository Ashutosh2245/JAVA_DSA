package DynamicProgramming;
public class UniquePathsIILC63Recursion {
    public static int uniquePathsWithObstacles(int[][] obstacleGrid) {

        int m = obstacleGrid.length;
        int n = obstacleGrid[0].length;

        return ways(0, 0, m, n, obstacleGrid);
    }

    public static int ways(int i, int j, int m, int n, int[][] grid) {
        if(i >= m || j >= n) return 0;
        if(grid[i][j] == 1) return 0;
        if(i == m-1 && j == n-1) return 1;

        return ways(i, j+1, m, n, grid) + ways(i+1, j, m, n, grid);
    }

    public static void main(String[] args) {
        int[][] grid = {{0,0,0},{0,1,0},{0,0,0}};
        System.out.println(uniquePathsWithObstacles(grid));
    }
}