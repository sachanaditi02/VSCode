import java.util.*;
public class ReverseANum 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        System.out.println(Reverse(n));
        sc.close();
    }
    static int Reverse(int n)
    {
        int dig=(int)(Math.log10(n))+1;
        return RevNum(n,dig);
    }
    static int RevNum(int n,int digits)
    {
        if(n%10==n)
        {
            return n;
        }
        int rem = n%10;
        return rem*(int)(Math.pow(10,digits-1))+RevNum(n/10,digits-1);
    }
}
