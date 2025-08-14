import java.util.*;
public class Triangle {

        public int minimumTotal(List<List<Integer>> triangle) {
            int n=triangle.size();
            int[][] dp=new int[n][n];
            int min=Integer.MAX_VALUE;
            dp[0][0]=triangle.get(0).get(0);
            for(int i=1;i<n;i++)
            {
                for(int j=0;j<=i;j++)
                {
                    int a=Integer.MAX_VALUE;
                    int b=Integer.MAX_VALUE;
                    if(i>=1 && j<i)
                    {
                        a=triangle.get(i).get(j)+dp[i-1][j];;
                    }
                    if(i>=1 && j>=1)
                    {
                        b=triangle.get(i).get(j)+dp[i-1][j-1];
                    }
                    dp[i][j]=Math.min(a,b);
                }
            }
            for(int i=0;i<n;i++)
            {
                min=Math.min(min,dp[n-1][i])
                ;        }
            return min;
        }

}
