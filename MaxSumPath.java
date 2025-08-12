import java.util.*;
public class MaxSumPath{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        String li1=sc.nextLine();
        String li2=sc.nextLine();
        LinkedList<Integer> l1=inputLL(li1);
        LinkedList<Integer> l2=inputLL(li2);
        int res=maxSum(l1,l2);
        System.out.println("The maximum sum path is: "+res);
        sc.close();

    }
    public static int maxSum(LinkedList<Integer> list1, LinkedList<Integer> list2)
    {
        int sum1 = 0, sum2 = 0, result=0;
        int i=0, j=0;
        while(i<list1.size() || j<list2.size())
        {
            while(i<list1.size()&&((j==list2.size()|| list1.get(i)<list2.get(j))))
            {
                sum1+=list1.get(i);
                i++;
            }
            while(j<list2.size()&&((i==list1.size()|| list2.get(j)<list1.get(i))))
            {
                sum2+=list2.get(j);
                j++;
            }
            if(i<list1.size()&&j<list2.size()&&list1.get(i).equals(list2.get(j)))
            {
                result+=Math.max(sum1,sum2)+list1.get(i);
                sum1=0;
                sum2=0;
                i++;
                j++;
            }
            
        }
        result+=(Math.max(sum1,sum2));
        return result;
    }
    public static LinkedList<Integer> inputLL(String str)
    {
        LinkedList<Integer> list = new LinkedList<Integer>();
        String[] strArray = str.split(" ");
        for (String s : strArray) 
        {
            if(s.equals("NULL"))
            {
                break;
            }
            list.add(Integer.parseInt(s));
        }
        return list;
    }
}