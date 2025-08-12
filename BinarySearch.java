
import java.util.*;
public class BinarySearch 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter elements of array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter target:");
        int key=sc.nextInt();
        System.out.println(BinSearch(arr, key,0, arr.length-1));
        sc.close();
    }
    static int BinSearch(int arr[], int key, int start, int end)
    {
        if(start>end)
        {
            return -1;
        }
        int mid=start+(end-start)/2;
        if(arr[mid]==key)
        {
            return mid;
        }
        if(key<arr[mid])
        {
            return BinSearch(arr, key, start, mid-1);
        }
        return BinSearch(arr,key,mid+1,end);
    }
    
}
