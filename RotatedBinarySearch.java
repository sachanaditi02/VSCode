import java.util.*;
public class RotatedBinarySearch 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of array");
        int n=sc.nextInt();
        System.out.println("Enter elements of array");
        int arr[]=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter element to search");
        int key=sc.nextInt();
        System.out.println(search(arr,key,0,n-1));
        sc.close();
    }   
    static int search(int[] arr, int key, int start, int end)
    {
        if(start>end)
        {
            return -1;
        }
        int mid = start + (end-start) / 2;
        if(arr[mid]==key)
        {
            return mid;
        }
        if(arr[mid]>=arr[start])
        {
            if(key>arr[start] && key<arr[mid])
            {
                return search(arr, key, start, mid-1);
            }
            else
            {
                return search(arr, key, mid+1, end);
            }
        }
        
        if(key>=arr[mid] && key<=arr[end])
        {
            return search(arr, key, mid+1, end);
        }
        return search(arr, key, start, mid-1);
    }  
}
