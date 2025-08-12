import java.util.*;
public class Print1toN 
{
    static void increasing(int n)
    {
        if(n==0)
        {
            return;
        }
        increasing(n-1);
        System.out.print(n+" ");
    }
    static void decreasing(int n)
    {
        if(n==0)
        {
            return;
        }
        
        System.out.print(n+" ");
        decreasing(n-1);
    }
    public static void main(String[] args)
    {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        increasing(n);
        System.out.println();
        decreasing(n);
        sc.close();
    }
}
