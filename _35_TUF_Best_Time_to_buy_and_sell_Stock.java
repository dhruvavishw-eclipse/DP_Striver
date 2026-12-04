import java.util.*;
public class _35_TUF_Best_Time_to_buy_and_sell_Stock {
    public static void main(String[] args) {
       int [] arr = {10, 7, 5, 8, 11, 9};
       int n=arr.length;

       System.out.println(stockBuySell(arr,n));  // 6
    }
   

    public static int stockBuySell(int[] arr, int n) {
       int min =arr[0];
       int max=0;
       for(int i=1;i<n;i++){
       int cost = arr[i]-min;
       max=Math.max(cost,max);
       min=Math.min(min,arr[i]);
       }

       return max;
    }

}


