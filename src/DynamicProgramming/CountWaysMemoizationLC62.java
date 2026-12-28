package DynamicProgramming;
import java.util.*;
public class CountWaysMemoizationLC62 {
    public static int count(int n, int m){
        int[][] dp = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j] = -1;
            }
        }
        return ways(0, 0, m, n, dp);

    }
    public static int ways(int sR, int sC, int eR, int eC, int[][] dp){
        if(sR >= eR || sC >= eC) return 0;
        if(sR == eR - 1 && sC == eC - 1) return 1;
        if(dp[sR][sC] != -1) return dp[sR][sC];
        return dp[sR][sC] = ways(sR, sC+1, eR, eC,dp) + ways(sR+1, sC, eR, eC,dp);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        System.out.println(count(m,n));
    }
}
