import java.util.*;
public class Fibonacci 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number n for nth fibonacci term:");
        int n=sc.nextInt();
        System.out.println(fibo(n));
        sc.close();
    }
    
    static int fibo(int n)
    {
        if(n<2)
        {
            return n;
        }
        return fibo(n-1)+fibo(n-2);
    }
}
