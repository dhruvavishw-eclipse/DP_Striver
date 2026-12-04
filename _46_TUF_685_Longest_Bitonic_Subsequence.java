import java.util.*;
public class _46_TUF_685_Longest_Bitonic_Subsequence {
    public static void main(String[] args) {
        // Input: arr = [10, 20, 30, 40, 50, 40, 30, 20]
        int [] arr = {10, 20, 30, 40, 50, 40, 30, 20};

        System.out.println(longestBitonicSequence( arr));   //8
    }
  
     public static int longestBitonicSequence( int[] nums) {
        int n=nums.length;
           int dp1 []=new int [n];

           for(int i=0;i<n;i++){
               for(int j=0;j<=i-1;j++){
                   if(nums[j]<nums[i]){
                       dp1[i]=Math.max(dp1[i],dp1[j]);
                   }
               }
               dp1[i] +=1;
           }

           int dp2 []=new int [n];
           int maxLen=0;

           for(int i=n-1;i>=0;i--){
               for(int j=i+1;j<=n-1;j++){
                   if(nums[j]<nums[i]){
                       dp2[i]=Math.max(dp2[i],dp2[j]);
                   }
               }
               dp2[i] +=1;
           }


            for(int i=0;i<n;i++){
            //    if(dp1[i]>1 && dp2[i]>1){ Because in TUf there will be strictly increasing and decreasing
               int len=dp1[i]+dp2[i]-1;
               maxLen=Math.max(maxLen,len);
            //    }
            }
            return maxLen;
            //  if(maxLen<3) return 0;  This is for LC
            //  return n-maxLen;

    }

}



