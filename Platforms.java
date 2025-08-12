import java.util.*;
public class Platforms
{
    public static void main(String[] args) 
    {
        Scanner sc=new Scanner(System.in);
        String ar=sc.nextLine();
        String dep=sc.nextLine();
        ArrayList<Integer> arrivals=inputAL(ar);
        ArrayList<Integer> departures=inputAL(dep);
        int res=platformCount(arrivals,departures);
        System.out.println(res);
        sc.close();
    }
    public static ArrayList<Integer> inputAL(String str)
    {
        ArrayList<Integer> list=new ArrayList<>();
        String[] arr=str.split(" ");
        for(String s:arr)
        {
            if(s.equals("NULL"))
            {
                break;
            }
            list.add(Integer.parseInt(s));
        }
        return list;
    }
    public static int platformCount(ArrayList<Integer> list1, ArrayList<Integer> list2)
    {
        Collections.sort(list1);
        Collections.sort(list2);
        int n=list1.size();
        int plat=0, max=0;
        int i=0,j=0;
        while(i<n && j<n)
        {
            if(list1.get(i)< list2.get(j))
            {
                plat++;
                i++;
                if(plat>max)
                {
                    max=plat;
                }
              
            }
            else
            {
                plat--;
                j++;
            }
        }
        return max;
    }
}