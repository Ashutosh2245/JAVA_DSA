package DynamicProgramming;
import java.util.*;
public class HouseRobberMemoizationLc198 {
    public static int maxAmount(int[] arr, int[] dp, int idx){
        int n = arr.length;
        if(idx >= n) return 0;

        if(dp[idx] != -1) return dp[idx];

        int take = arr[idx] + maxAmount(arr, dp, idx+2);
        int skip = maxAmount(arr, dp, idx+1);

        return dp[idx] = Math.max(take, skip);
    }
    public static int rob(int[] arr){
        int[] dp = new int[arr.length];
        Arrays.fill(dp, -1);

        return maxAmount(arr, dp, 0);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int ans = rob(arr);
        System.out.println(ans);
    }
}
