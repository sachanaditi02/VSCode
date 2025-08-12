import java.util.*;
public class LcmGcd 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the two numbers: ");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int gcd=gcd(a,b);
        int lcm=(a/gcd)*b;
        System.out.println("GCD of "+a+" and "+b+" is "+gcd);
        System.out.println("LCM of "+a+" and "+b+" is "+lcm);
        sc.close();
    }
    private static int gcd(int a, int b)
    {
        while(b!=0)
        {
            System.out.println("before"+a+" "+b);
            a%=b;
            System.out.println("after"+a+" "+b);
            int temp=a;
            a=b;
            b=temp;
        }
        System.out.println("return"+a+" "+b);
        return a;
    }     
}
