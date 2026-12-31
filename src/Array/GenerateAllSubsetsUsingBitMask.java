package Array;
public class GenerateAllSubsetsUsingBitMask {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30};
        int n = arr.length;

        for(int m = 0; m < (1 << n); m++){
            for(int i = 0; i < n; i++){

                if((m & (1 << i)) != 0){
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println();
        }
    }
}
