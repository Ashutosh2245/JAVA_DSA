package DynamicProgramming;
import java.util.*;
public class HouseRobberIITabulation {
    public static int maxAmount(int[] arr, int st, int end){
        int n = end - st + 1;

        if(n == 1) return arr[st];
        int[] dp = new int[n];

        dp[0] = arr[st];
        dp[1] = Math.max(arr[st], arr[st+1]);

        for (int i = 2; i < n; i++) {
            dp[i] = Math.max(arr[st+i]+dp[i-2], dp[i-1]);
        }

        return dp[n - 1];
    }

    public static int rob(int[] arr){
        int n = arr.length;
        if(n == 1) return arr[0];

        int case1 = maxAmount(arr, 0, n-2);
        int case2 = maxAmount(arr, 1, n-1);

        return Math.max(case1, case2);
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
