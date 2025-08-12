import java.util.*;
public class SubSetDuplicates 
{
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the size of first set");
        int n=sc.nextInt();
        System.out.println("Enter elements of array:");
        int[] arr=new int[n];
        for(int i=0;i<n;i++)
        {
            arr[i]=sc.nextInt();
        }
        System.out.println(subsetDupli(arr));
        sc.close();
    }
    static List<List<Integer>> subsetDupli(int[] arr)
    {
        Arrays.sort(arr);
        List<List<Integer>> outer = new ArrayList<>();
        outer.add(new ArrayList<>());
        int start=0, end=0;
        for(int j=0;j<arr.length;j++)
        {
            start=0;
            if(j>0 && arr[j]==arr[j-1])
            {
                start=end+1;
            }
            end=outer.size()-1;
            int n=outer.size();
            for(int i=start;i<n;i++)
            {
                List<Integer> internal=new ArrayList<>(outer.get(i));
                internal.add(arr[j]);
                outer.add(internal);
            }
        }
        return outer;
    }   
}
