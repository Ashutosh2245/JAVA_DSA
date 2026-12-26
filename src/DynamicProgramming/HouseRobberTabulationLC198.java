package DynamicProgramming;
import java.util.*;
public class HouseRobberTabulationLC198 {
    public static int maxAmount(int[] arr){
        int n = arr.length;
        if(n == 1) return arr[0];

        int[] dp = new int[n];
        dp[0] = arr[0];
        dp[1] = Math.max(arr[0], arr[1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(arr[i]+dp[i-2], dp[i-1]);
        }

        return dp[n-1];
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = maxAmount(arr);
        System.out.println(ans);
    }
}
