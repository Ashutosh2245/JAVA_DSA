package DynamicProgramming;
import java.util.*;
public class CountWaysRecursionLC62 {
    public static int count(int n, int m){
        return ways(0, 0, m, n);

    }
    public static int ways(int sR, int sC, int eR, int eC){
        if(sR >= eR || sC >= eC) return 0;
        if(sR == eR - 1 && sC == eC - 1) return 1;

        return ways(sR, sC+1, eR, eC) + ways(sR+1, sC, eR, eC);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int n = sc.nextInt();

        System.out.println(count(m, n));
    }
}
