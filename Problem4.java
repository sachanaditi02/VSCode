import java.util.*;
public class Problem4
{
    public static int MaxValue(int cap, int wt[], int ct[],int n )
    {   
        int x;
        int arr[][]=new int[n+1][cap+1];
        for(int i=0;i<=n;i++)
        {
            arr[i][0]=0;
        }
        for(int j=1; j<=cap; j++)
        {
            arr[0][j]=0;
        }
        for(int i=1; i<=n;i++)
        {
            for(int j=1; j<cap; j++)
            {
                if(wt[i-1]<=j)
                {
                    x=j-wt[i-1];
                    arr[i][j]=Math.max(ct[i-1]+arr[i-1][x],arr[i-1][j]);
                }
                else
                {
                    arr[i][j]=arr[i-1][j];
                }
            }
        }
        return (arr[n][cap]);
    }
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("Number of Items=");
        int N = sc.nextInt();
        int cost[]=new int[N];
        System.out.print("Cost of Items=");
        for(int i=0; i<N;i++)
        {
            cost[i] = sc.nextInt();
        }
        int weight[]=new int[N];
        System.out.print("Weight of Items=");
        for(int i=0; i<N;i++)
        {
            weight[i] = sc.nextInt();
        }
        System.out.print("Max Capacity=");
        int cap=sc.nextInt();
        int profit=MaxValue(cap,weight,cost,N);
        System.out.println(profit);
        sc.close();
    }

}