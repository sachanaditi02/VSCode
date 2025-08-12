import java.util.*;
public class Problem2
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("N:Number of Packets=");
        int N=sc.nextInt();
        System.out.print("M:Number of Students=");
        int M=sc.nextInt();
        int arr[]=new int[N];
        for(int i=0;i<N;i++)
        {
            arr[i]=sc.nextInt();
        }
        int res= minDiff(N, M, arr);
        System.out.println(res);
        sc.close();
    }
    public static int minDiff(int n,int m, int arr[])
    {
        Arrays.sort(arr);
        System.out.println(arr);

        return 0;
    }
}