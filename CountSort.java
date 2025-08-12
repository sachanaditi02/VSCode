import java.util.*;
public class CountSort 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of Array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter the elements of Array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        
        System.out.println("Sorted Array:"+Arrays.toString(countSort(arr)));
        
        sc.close();
    } 
    static int[] countSort(int inp[])
    {
        int n=inp.length;
        int max=inp[0];
        for(int i=1;i<n;i++)
        {
            if(inp[i]>max)
            {
                max=inp[i];
            }
        }
        int[] count=new int[max+1];
        for(int i=0;i<n;i++)
        {
            count[inp[i]]++;
        }
        for(int i=1;i<=max;i++)
        {
            count[i]+=count[i-1];
        }
        int output[]=new int[n];
        for(int i=n-1;i>=0;i--)
        {
            output[count[inp[i]]-1]=inp[i];
            count[inp[i]]--;
        }
        return output;
    }   
}
