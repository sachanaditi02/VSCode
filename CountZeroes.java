import java.util.*;
public class CountZeroes 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        System.out.println(Count(n,0));
        sc.close();
    }
    static int Count(int N, int count)
    {
        if(N==0)
        {
            return count;
        }
        int rem=N%10;
        if(rem==0)
        {
            return Count(N/10,count+1);
        }
        return Count(N/10, count);
    }
}
