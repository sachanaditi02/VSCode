import java.util.*;

public class MathMinds {
    public static void main(String args[])
    {
        Scanner sc =new Scanner (System.in);
        int N=sc.nextInt();
        int num[]=new int[N];
        for(int i=0;i<N;i++)
        {
           num[i]=sc.nextInt();
        }
        String Password=generatePassword(num);
        System.out.println(Password);
        sc.close();
    }
    public static boolean isStable(int n)
    {
        String str=Integer.toString(n);
        int digitcount[]=new int[10];
        
        for(char ele:str.toCharArray())
        {
            digitcount[ele-'0']++;
        }
        
        int freq=0;
        for(int count:digitcount)
        {
            if(count>0)
            {
                if(freq==0)
                {
                    freq=count;
                }
                else if(count!=freq)
                {
                    return false;
                }
            }
        }
        return true;
    }
    public static String generatePassword(int num[])
    {
        int stable=0;
        int unstable=0;
        for(int n:num)
        {
            if(Integer.toString(n).length()>2)
            {
                if(isStable(n))
                {
                    stable+=n;
                }
                else
                {
                    unstable+=n;
                }
            }
        }
        int pass=stable-unstable;
        int rev=0;
        while(pass>0)
        {
            int d=pass%10;
            rev=rev*10+d;
            pass=pass/10;
        }
        String ans=Integer.toString(rev);
        return ans;
    }
}
