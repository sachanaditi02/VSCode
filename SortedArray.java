//Check whether the given array is sorted or not.
import java.util.*;
public class SortedArray 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(Check(arr,0));
        sc.close(); 
    }
    static boolean Check(int arr[], int i)
    {
        if(i==arr.length-1)
        {
            return true;
        }
        return arr[i]<arr[i+1]&& Check(arr, i+1);
    }
}
