
import java.util.*;
public class ProdOfDigits 
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number:");
        int n=sc.nextInt();
        System.out.println(ProductDigits(n));
        sc.close();
    }
    static int ProductDigits(int n)
    {
        if(n%10==n)
        {
            return n;
        }
        return ProductDigits(n/10)*(n%10);
    }
}
