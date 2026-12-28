package DynamicProgramming;
import  java.util.*;
public class CountDerangementTabulation {
    public static int count(int n){
        int[] dp = new int[n+1];
        dp[0] = 1;
        if(n > 0) dp[1] = 0;
        if(n > 1) dp[2] = 1;

        for (int i = 3; i <= n; i++) {
            dp[i] = (i-1)*(dp[i-1] + dp[i-2]);
        }
        return dp[n];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println(count(n));
    }
}
