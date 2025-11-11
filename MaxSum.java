package Classwork;

class MaxSum {
    static int findMaxSum(int[]arr, int n){
        int res= Integer.MIN_VALUE;
        for(int i=0;i<n;i++){
            int prefix_sum= arr[i];
            for(int j =0; j<i;j++)
                prefix_sum+= arr[j];
                int suffix_sum= arr[i];
                for (int k = n-1; k>i;k--)
                    suffix_sum+= arr[k];
                    if(prefix_sum==suffix_sum){
                        res = Math.max(res, prefix_sum);
                }
        }
        return res;
    }
    public static void main(String[]args){
    }
}

