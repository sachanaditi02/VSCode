import java.util.*;
public class LinkedList3
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.print("head=");
        String head=sc.nextLine();
        LinkedList<Integer> li= input(head);
        
        System.out.print("left=");
        int left=sc.nextInt();
        System.out.print("right=");
        int right=sc.nextInt();
        
        LinkedList<Integer> res= rev(li,left,right);
        System.out.println(res);
        sc.close();
    }
    public static LinkedList<Integer> input(String str)
    {
        LinkedList<Integer> list=new LinkedList<>();
        String[] arr=str.split(" ");
        for(String s:arr)
        {
            if(s.equalsIgnoreCase("NULL"))
            {
                break;
            }
            list.add(Integer.parseInt(s));
        }
        return list;
    }
    public static LinkedList<Integer> rev(LinkedList<Integer> list, int left, int right)
    {
        int beg=left-1;
        int end=right-1;
     
        while(beg < end)
        {
            int temp=list.get(beg);
            list.set(beg, list.get(end));
            list.set(end, temp);
            beg++;
            end--;
        }
        return list;
    }
}