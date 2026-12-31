package DynamicProgramming;
public class CountSquaresWithOneLC1277Tabulation {
    public static int countSquares(int[][] mat){
        int m = mat.length;
        int n = mat[0].length;

        int[][] dp = new int[m][n];
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if(mat[i][j] == 0) dp[i][j] = 0;
                else if(i == 0 || j == 0) dp[i][j] = 1;
                else{
                    int left = dp[i][j-1];
                    int up = dp[i-1][j];
                    int dia = dp[i-1][j-1];
                    dp[i][j] = 1 + Math.min(left, Math.min(up, dia));
                }
                count = count + dp[i][j];
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] mat = {{0,1,1,1},{1,1,1,1},{0,1,1,1}};
        System.out.println(countSquares(mat));
    }
}
