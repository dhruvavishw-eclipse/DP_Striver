import java.util.*;
public class _33_LC_72_Edit_Distance {
    public static void main(String[] args) {
        // Input: word1 = "horse", word2 = "ros" 
        String word1 = "horse";
        String word2 = "ros";
      
     
         System.out.println(minDistance(word1, word2)); // Output: 3
    }
  
 
     public static int minDistance(String word1, String word2) {
        StringBuilder sb1=new StringBuilder(word1);
        StringBuilder sb2=new StringBuilder(word2);
        int m=sb1.length(),n=sb2.length();
        int [][] dp=new int [m][n];
        for(int i=0;i<m;i++) 
           for(int j=0;j<n;j++) dp[i][j]=-1;
           
           
           return mo(m-1,n-1,sb1,sb2,dp);
       
    }
    

    public static int mo(int i,int j,StringBuilder sb1,StringBuilder sb2, int [][] dp){
        if(i<0) return j+1;
        if(j<0) return i+1;
        if(dp[i][j]!=-1) return dp[i][j];
        if(sb1.charAt(i)==sb2.charAt((j))) return dp[i][j]= mo(i-1,j-1,sb1,sb2,dp);
        else{
           int del=mo(i-1,j,sb1,sb2,dp);
           int ins=mo(i,j-1,sb1,sb2, dp);
           int rep=mo(i-1,j-1,sb1,sb2, dp);
           return dp[i][j]=1+Math.min(del,Math.min(ins,rep));
        }
    }


}

