package DynamicProgramming;
import java.util.*;
public class CountDerangementMemoization {
    public static int count(int n, int[] dp){
        if(n == 0) return 1;
        if(n == 1) return 0;
        if(n == 2) return 1;

        if(dp[n] != -1) return dp[n];

        return dp[n] = (n-1) * (count(n-1,dp) + count(n-2, dp));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] dp = new int[n+1];
        Arrays.fill(dp, -1);

        System.out.println(count(n, dp));
    }
}
