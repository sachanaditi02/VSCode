import java.util.*;
public class LinearSearch 
{
    public static void main(String[] args) 
    {
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array:");
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        int target = sc.nextInt();
        System.out.println(find(arr, target, 0));
        System.out.println(findIndex(arr, target, 0));
        System.out.println(findLastIndex(arr, target, arr.length-1));
        findAllIndex(arr, target, 0);
        System.out.println(list);
        sc.close();
    }
    static boolean find(int arr[], int target, int index)
    {
        if(index==arr.length)
        {
            return false;
        }
        return (arr[index]==target) || find(arr, target, index+1);
    }
    static int findIndex(int arr[], int target, int index)
    {
        if(index == arr.length)
        {
            return -1;
        }
        if(arr[index] == target)
        {
            return index;
        }
        return findIndex(arr, target, index+1);
    }
    static int findLastIndex(int arr[], int target, int index)
    {
        if(index == -1)
        {
            return -1;
        }
        if(arr[index] == target)
        {
            return index;
        }
        return findLastIndex(arr, target, index-1);
    }
    static ArrayList<Integer> list=new ArrayList<>();
    static void findAllIndex(int arr[], int target, int index)
    {
        if(index==arr.length)
        {
            return;
        }
        if(arr[index]==target)
        {
            list.add(index);
        }
        findAllIndex(arr, target, index+1);
    }

    static ArrayList<Integer> findAllIndex2(int arr[], int target, int index)
    {
        ArrayList<Integer> list=new ArrayList<>();
        if(index==arr.length)
        {
            return list;
        }
        if(arr[index]==target)
        {
            list.add(index);
        }
        ArrayList<Integer> ansfrombelowCalls=findAllIndex2(arr, target, index+1);
        list.addAll(ansfrombelowCalls);
        return list;
    }
}
