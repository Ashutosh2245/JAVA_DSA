package DynamicProgramming;
import java.util.*;
public class HouseRobberRecursionLC198 {
    public static int amount(int[] arr, int idx){
        if(idx >= arr.length) return 0;

        int take = arr[idx] + amount(arr, idx+2);
        int skip = amount(arr, idx+1);

        return Math.max(take, skip);
    }

    public static int rob(int[] arr){
        return amount(arr, 0);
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
